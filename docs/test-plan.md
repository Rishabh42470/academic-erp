# Test Plan – Academic ERP Project 4.3

Status key: **Implemented in source** means code exists; it does not mean an end-to-end run was performed in this environment. Run the manual checks before viva.

| ID | Test | Expected result | Source status |
|---|---|---|---|
| TC01 | Login with employee@erp.com / Password@123 | USER token; employee dashboard | Implemented in source |
| TC02 | Login with wrong password | 401, readable error; no 500 | Implemented in source |
| TC03 | Submit blank/invalid email | 400 validation response | Implemented in source |
| TC04 | Open employee profile and salary summary | Current user's details and latest salary | Implemented in source |
| TC05 | View salary history | Only current employee's records, newest first | Implemented in source |
| TC06 | Download a listed salary slip | PDF for selected payment ID | Implemented in source |
| TC07 | Request a nonexistent/other employee payment ID | 404; no other employee data | Implemented in source |
| TC08 | Call salary APIs without token | 401/unauthenticated response | Implemented in source |
| TC09 | Login as admin@erp.com / Admin@123 | ADMIN dashboard | Implemented in source |
| TC10 | USER calls /api/admin/overview | 403 Forbidden | Implemented in source |
| TC11 | ADMIN calls /api/admin/overview | Counts returned | Implemented in source |
| TC12 | Google OAuth with registered Google email | JWT redirect; assigned role retained | Requires Google credentials + manual run |
| TC13 | Google OAuth with unregistered email | Redirect with account-not-registered error | Implemented in source; requires Google credentials |
| TC14 | Database creation/migration scripts | Tables, keys and role column present | SQL scripts supplied; run manually |

## Viva demo sequence
1. Start MySQL and backend; show successful startup.
2. Sign in as normal employee and show salary summary/history.
3. Download two different months and verify month/year and amounts in each PDF.
4. Sign out and sign in as Admin; show admin overview.
5. Using employee token, call `/api/admin/overview` and show 403.
6. Try invalid password and invalid email to demonstrate exception/validation handling.
7. Demonstrate Google login only after configuring OAuth credentials and registering both Google accounts.

## Important verification note
The ZIP was statically inspected and source changes were made. Maven is not installed in the file-processing environment, and no Google OAuth credentials or your local MySQL server are available here. Therefore backend compilation, database integration, and live Google OAuth are **not certified as executed**. Run the commands in README on your Mac and resolve any environment-specific configuration errors before submission.
