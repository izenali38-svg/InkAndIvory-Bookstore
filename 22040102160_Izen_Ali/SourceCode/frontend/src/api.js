export async function api(path,{token,method='GET',body}={}) {
  const headers={Accept:'application/json'};
  if(token) headers.Authorization=`Bearer ${token}`;
  if(body!==undefined) headers['Content-Type']='application/json';
  let response;
  try {response=await fetch('/api'+path,{method,headers,body:body===undefined?undefined:JSON.stringify(body)});}
  catch {throw new Error('Cannot reach the server. Check that Spring Boot is running.');}
  const data=await response.json().catch(()=>null);
  if(!response.ok){const error=new Error(data?.message||`Request failed (${response.status})`);error.status=response.status;throw error;}
  return data;
}
export const money = value => new Intl.NumberFormat('tr-TR',{style:'currency',currency:'TRY'}).format(value);
export const date = value => new Date(value).toLocaleString();
