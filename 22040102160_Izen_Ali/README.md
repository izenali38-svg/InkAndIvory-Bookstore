# INK & IVORY — Web Design and Programming Final Project 2026

A bookstore e-commerce demo built with React, Material UI, Java Spring Boot, Spring Security and PostgreSQL. It supports customer registration/login, a catalog, shopping cart, demo orders with transaction history, public product Q&A and a role-protected administrator dashboard. All sample prices are in Turkish lira. No real payment is collected.

## 1. Folder structure

```
InkAndIvory/
  Project_Report.pdf
  README.md
  Presentation_Guide.md
  WINDOWS_CMD_SETUP.md
  SourceCode/
    frontend/        React + Material UI + Vite
    backend/         Java 17 + Spring Boot + Maven
    database/        PostgreSQL SQL restore file and export instructions
```

## 2. Prerequisites

If Verox Store already runs on your laptop, reuse the installed Java, Maven, Node.js and PostgreSQL. No reinstall required. This project uses its own database `inkivorydb`, backend port 8081 and frontend port 5174; leave Verox data unchanged. See WINDOWS_CMD_SETUP.md for exact commands.

Install Java JDK 17 or 21, Apache Maven 3.9+, Node.js 20 or 22 (with npm), and PostgreSQL 15 or newer (including `psql` and `pg_dump`). Use a terminal, PowerShell or the IntelliJ terminal. Verify using `java -version`, `mvn -v`, `node -v`, `npm -v`, and `psql --version`. First-time Maven/npm downloads need internet. The same dependency versions as the previous project are retained; review npm audit findings before any deployment. Avoid blindly applying forced major-version upgrades. On Windows, add PostgreSQL's `bin` directory to PATH if psql is not recognized.

## 3. Create the database

Start your local PostgreSQL service. From the project root, run:

```sh
psql -U postgres -h localhost -p 5432 -d postgres -c "CREATE DATABASE inkivorydb;"
psql -U postgres -h localhost -p 5432 -d inkivorydb -v ON_ERROR_STOP=1 -f SourceCode/database/inkivorydb_backup.sql
```

Enter your own PostgreSQL password when prompted. If the database already exists, skip CREATE DATABASE. The SQL script creates the tables and six sample products. Alternatively, create an empty `inkivorydb` in pgAdmin and let Spring Boot initialize the tables when it starts. Do not run this script against any existing non-project database.

Optional: instead of a local installation, run `docker compose -f SourceCode/database/compose.yaml up -d` from the root (requires Docker). This uses the default development credentials `postgres/postgres`; do not start it on the same port as another PostgreSQL server.

## 4. Start the Java backend

Open a terminal at the project root:

```sh
cd SourceCode/backend
mvn spring-boot:run
```

Defaults: host localhost, port 5432, database inkivorydb, user postgres, password postgres. If your PostgreSQL password differs, edit `src/main/resources/application.properties` (only locally) or set the environment variable `DB_PASSWORD` before running Maven. Example PowerShell: `$env:DB_PASSWORD='your-password'`; macOS/Linux: `export DB_PASSWORD='your-password'`. The other environment variables are `DB_URL`, `DB_USER`, `JWT_SECRET`, `DEMO_ENABLED`, `DEMO_ADMIN_PASSWORD`, and `DEMO_USER_PASSWORD`.

Spring Boot initializes missing tables and catalog rows, validates the JPA schema, and creates the demonstration accounts if they do not exist. The API runs at http://localhost:8081. Verify with `curl http://localhost:8081/api/products` or open that URL in your browser. You should see JSON with six products on a clean database.

## 5. Start the React frontend

Leave the backend running. Open a second terminal at the project root:

```sh
cd SourceCode/frontend
npm install
npm run dev
```

Open **http://127.0.0.1:5174**. Vite proxies `/api` to Spring Boot. No extra CORS configuration is needed in this local development setup. For a production bundle run `npm run build`; `npm run preview` previews it locally with the same API proxy.

## 6. Demo accounts

| Role | Email | Password |
|---|---|---|
| Customer | user@inkivory.test | User123! |
| Administrator | admin@inkivory.test | Admin123! |

These are educational accounts, not real user accounts. New registrations always receive the USER role. A random JWT signing key is generated at startup unless a secret of at least 32 bytes is provided. Tokens expire after two hours; refreshing the frontend or restarting with a random signing key requires signing in again. For any public deployment, disable demonstration seeding, remove already-created demo users safely, configure a strong secret, use HTTPS, add rate limiting and review privacy controls. This app is intended for local demonstration only.

## 7. Verify the project before submission

1. Sign in as the customer. Add two copies of The Midnight Atlas to the cart, place a demo order, check order date and total in My orders, then ask a question from a product's Q&A dialog.
2. Sign out and sign in as the admin. Add a product, change its stock, open Respond to messages and answer the question.
3. Sign out, sign in as the customer again, and confirm the reply appears in the product Q&A. Register another account and verify that its purchase history is empty.
4. Run backend unit tests: `mvn test` from `SourceCode/backend`. Run frontend build: `npm run build` from `SourceCode/frontend`.
5. With the backend running, run `python SourceCode/database/smoke_test.py` from the project root (or `python3` on macOS/Linux). This end-to-end API test creates a uniquely named product and two temporary accounts, checks permissions, checkout, order isolation, stock, Q&A, invalid stock and insufficient-stock rollback. It modifies only the project database; do not run against a real store. The test expects the default admin credentials.

**Verification status:** The deliverable adapts the previously working Verox architecture; local source checks were performed, but Maven, PostgreSQL and downloaded frontend dependencies were not available in the generation environment. Full compilation, database restore, browser rendering and integration tests must be run on your laptop. The six book titles and covers are fictional demonstration catalog entries. The SQL restore script is included; it is not an actual `pg_dump` export from a live PostgreSQL server.

## 8. Export database for final submission (required)

After the project runs and you have completed the demo, export the live database. From the project root:

```sh
pg_dump -U postgres -h localhost -p 5432 -d inkivorydb -F c -f SourceCode/database/inkivorydb_backup.dump
```

If you use Docker without local pg_dump, from the project root run `docker compose -f SourceCode/database/compose.yaml exec -T db pg_dump -U postgres -d inkivorydb -F c -f /tmp/inkivorydb_backup.dump` then `docker compose -f SourceCode/database/compose.yaml cp db:/tmp/inkivorydb_backup.dump SourceCode/database/inkivorydb_backup.dump`. See database/README.md for restoration steps. Only use demonstration data in the export.

## 9. Submit and present

- Verify all features on your own laptop and understand the architecture using Presentation_Guide.md.
- Print Project_Report.pdf double-sided; write your name, student ID and signature on the first page. The PDF is five pages long.
- Copy the project folder, remove `frontend/node_modules`, `frontend/dist`, `backend/target`, any local secrets and `.git` if present. Keep all source files, `application.properties`, the report and the generated database dump.
- ZIP the cleaned folder. Upload the same content to ALMS and GitHub by Monday, December 21, 2026, before 23:59. The instructor allows five updates to ALMS. Do not submit by email.
- Bring your laptop and printed report for the in-person presentation on Tuesday, December 22, 2026. The presentation is two minutes plus one minute of questions. Attendance points and presentation performance are not supplied by the code.
