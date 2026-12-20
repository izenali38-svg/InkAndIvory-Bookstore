# PostgreSQL database

`inkivorydb_backup.sql` is a plain SQL restore script containing all five tables, foreign keys, constraints, indexes and sample product data. It is authored from the same schema and seed files used by the backend. Demo users are created at startup with BCrypt password hashes. No personal data is included. A genuine custom-format dump could not be generated here because PostgreSQL is unavailable.

After starting and testing the application, run this from the root:

```
pg_dump -U postgres -h localhost -p 5432 -d inkivorydb -F c -f SourceCode/database/inkivorydb_backup.dump
```

Restore the generated custom-format dump into a **new, empty** database:

```
createdb -U postgres -h localhost inkivory_restore
pg_restore -U postgres -h localhost -d inkivory_restore --no-owner --no-privileges --exit-on-error SourceCode/database/inkivorydb_backup.dump
```

To restore the included plain SQL script, use psql, not pg_restore. See the main README for instructions. Do not commit real user details or your real database password to GitHub.
