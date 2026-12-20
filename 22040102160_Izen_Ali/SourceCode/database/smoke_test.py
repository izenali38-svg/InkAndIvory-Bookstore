"""Run against a local development backend. Creates demonstration records."""
import json, urllib.request, urllib.error, uuid
BASE='http://localhost:8081/api'
def call(path, method='GET', body=None, token=None, status=200):
    headers={'Accept':'application/json'}
    if token: headers['Authorization']='Bearer '+token
    data=None if body is None else json.dumps(body).encode()
    if data is not None: headers['Content-Type']='application/json'
    req=urllib.request.Request(BASE+path, data=data, headers=headers, method=method)
    try:
        with urllib.request.urlopen(req, timeout=15) as r: code=r.status; raw=r.read()
    except urllib.error.HTTPError as e: code=e.code; raw=e.read()
    assert code==status, f'{method} {path}: expected {status}, got {code}: {raw!r}'
    return json.loads(raw) if raw else None

def main():
    suffix=uuid.uuid4().hex[:10]
    admin=call('/auth/login','POST',{'email':'admin@inkivory.test','password':'Admin123!'})['token']
    customer=call('/auth/register','POST',{'name':'Test Customer','email':f'test-{suffix}@inkivory.test','password':'User123!'},status=201)
    token=customer['token']; assert customer['role']=='USER'
    other=call('/auth/register','POST',{'name':'Other Customer','email':f'other-{suffix}@inkivory.test','password':'User123!'},status=201)['token']
    product={'name':'Smoke Book '+suffix,'description':'Temporary test product','category':'Fiction','price':100.50,'stock':5,'color':'#66796D'}
    call('/admin/products','POST',product,token,status=403)
    call('/orders',status=401)
    p=call('/admin/products','POST',product,admin,status=201); pid=p['id']
    call(f'/admin/products/{pid}/stock','PATCH',{'stock':-1},admin,status=400)
    call(f'/admin/products/{pid}/stock','PATCH',{'stock':6},admin)
    order=call('/orders','POST',{'items':[{'productId':pid,'quantity':2}]},token,status=201)
    assert order['total']==201 and order['createdAt'] and order['items'][0]['quantity']==2
    assert any(o['id']==order['id'] for o in call('/orders',token=token))
    assert call('/orders',token=other)==[]
    call('/orders','POST',{'items':[{'productId':pid,'quantity':5}]},token,status=409)
    assert next(p for p in call('/products') if p['id']==pid)['stock']==4
    q=call(f'/products/{pid}/questions','POST',{'message':'Is this a paperback?'},token,status=201)
    call(f'/admin/questions/{q["id"]}/answer','PATCH',{'answer':'Yes.'},token,status=403)
    assert any(x['id']==q['id'] for x in call('/admin/questions',token=admin))
    call(f'/admin/questions/{q["id"]}/answer','PATCH',{'answer':'Yes, paperback.'},admin)
    assert call(f'/products/{pid}/questions')[0]['answer']=='Yes, paperback.'
    print('PASS: registration, permissions, stock, purchase history, isolation, rejection, Q&A')
if __name__=='__main__': main()
