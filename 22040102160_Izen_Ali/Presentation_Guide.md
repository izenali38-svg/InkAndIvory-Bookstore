# Two-minute presentation and one-minute Q&A

Practice this on your laptop and explain the project in your own words. Open the site and have both demo credentials ready. Ask a sample question such as “Is The Midnight Atlas available in paperback?” beforehand if needed.

## Live demonstration (2 minutes)

| Time | What to show and explain |
|---|---|
| 0:00–0:20 | "Ink & Ivory is a online bookstore. I used React and Material UI for the frontend, Spring Boot for the REST API, and PostgreSQL for persistent data." Show the catalog and search. |
| 0:20–0:50 | Sign in as the customer, add a product to the cart, place a demo order, and show My orders with the order date and total. "The server calculates prices and reduces stock in a transaction." |
| 0:50–1:10 | Open a product's Q&A and ask a short question. Sign out. |
| 1:10–1:45 | Sign in as admin. Show Add products, Modify stock, and Respond to messages. Publish a reply. |
| 1:45–2:00 | Explain: "Controllers accept requests, services implement logic, repositories access PostgreSQL, entities represent tables, DTOs define API data, and Spring Security protects admin operations." |

If the instructor wants to see the reply, switch back to the shop and open the same product Q&A. The reply is public. Keep the browser open and avoid spending the demo time on installing tools.

## Likely questions and short answers

1. **What is a Controller?** It maps HTTP endpoints to service methods. Example: OrderController receives POST /api/orders.
2. **What is a Service?** It implements business rules. OrderService checks stock, calculates totals and saves purchases atomically.
3. **What is a Repository?** It is a Spring Data JPA interface used to query and save entities. ProductRepository also uses a pessimistic write lock.
4. **Entity vs DTO?** Entities map to PostgreSQL tables. DTOs define request and response data; passwords never appear in responses.
5. **How does authentication work?** AuthService verifies BCrypt password hashes and issues a signed JWT. JwtFilter verifies its signature and expiry and retrieves the user's current role from the database.
6. **Can a customer become admin by modifying React?** No. Backend SecurityConfig restricts /api/admin/** to ADMIN. Registration hardcodes USER.
7. **Why is @Transactional used?** If any item is invalid or stock is insufficient, the operation rolls back so no partial order or stock change is saved.
8. **Why lock product rows?** Concurrent orders cannot both consume the same available stock. Products are locked in ID order to reduce deadlocks.
9. **How are past prices preserved?** OrderItem stores the product name, price and quantity at purchase time rather than reading the current catalog price.
10. **How is history isolated?** The backend uses the authenticated Principal email, not a user ID supplied by the browser.
11. **How do Q&A replies work?** Questions are linked to product and user; the admin updates answer and answered_at; the public product Q&A endpoint returns the replies.
12. **How are errors handled?** Bean Validation checks request DTOs; ApiException and ApiErrorHandler return JSON and appropriate HTTP codes, with Spring Security returning 401/403.
13. **What is Material UI?** A React component library used for cards, buttons, dialogs, tabs, alerts and form controls.
14. **Is there a payment gateway?** No. The course project records simulated purchases; it does not accept real payments.
15. **What is the database export?** The SQL file restores the schema and demo catalog. After running PostgreSQL, pg_dump creates the required custom-format backup of actual database data.

## Code locations to know

- `frontend/src/App.jsx`: navigation, catalog, cart, sign in and history, product questions.
- `frontend/src/Admin.jsx`: all three required administrator tabs.
- `frontend/src/api.js`: HTTP fetch helper and Bearer token.
- `backend/src/main/java/com/inkivory/store/controller`: REST endpoints.
- `backend/src/main/java/com/inkivory/store/service`: business logic.
- `backend/src/main/java/com/inkivory/store/security`: login token validation and role authorization.
- `backend/src/main/resources/schema.sql`: database schema.

Before presenting, run the checklist in README.md and be able to locate each file. Do not claim that features were tested until you have actually run them.
