# Academic ERP – Project 4.3: Employee View Salary History

Full-stack academic project using React + Vite, Spring Boot 3, Spring Security, JWT, Google OAuth2, MySQL and PDFBox.

## Implemented functionality
- Employee email/password login and Google OAuth2 sign-in for registered accounts
- ADMIN and USER roles; separate demo administrator and employee accounts
- Role-protected `/api/admin/**` endpoint
- Employee salary summary and chronological disbursement history
- Download salary slip PDF for an individual payment
- Employee identity is taken from the authenticated token; a user cannot request another employee's salary slip by changing an ID
- Request validation and consistent API error responses
- SQL schema, migration and sample data scripts in `database/`

## Requirements
- Java 17+
- Maven 3.9+
- Node.js 20+
- MySQL 8+

## 1. Configure MySQL
Create a database user (adjust credentials to your local MySQL setup):
```sql
CREATE DATABASE IF NOT EXISTS academic_erp;
CREATE USER IF NOT EXISTS 'erp_user'@'localhost' IDENTIFIED BY 'ChooseYourOwnPassword';
GRANT ALL PRIVILEGES ON academic_erp.* TO 'erp_user'@'localhost';
FLUSH PRIVILEGES;
```
SQL design scripts are in `database/`. The application can create the database if the MySQL account has permission.

## 2. Configure backend environment
Copy `.env.example` values into your terminal environment (do not commit real secrets). Example:
```bash
export DB_USERNAME='erp_user'
export DB_PASSWORD='your-local-mysql-password'
export JWT_SECRET='replace-with-a-random-secret-at-least-32-bytes-long'
```

### Google OAuth2 setup (required for Google login)
1. In Google Cloud Console, create an OAuth 2.0 Client ID of type **Web application**.
2. Add this Authorized redirect URI: `http://localhost:8080/login/oauth2/code/google`.
3. Set your client values in the terminal before starting the backend:
```bash
export GOOGLE_CLIENT_ID='your-google-client-id'
export GOOGLE_CLIENT_SECRET='your-google-client-secret'
```
4. Register each Google email in the `employees` table and assign its `role` as `ADMIN` or `USER`. OAuth intentionally rejects Google accounts that are not already registered.
5. Restart the backend. The login page's **Continue with Google** button will start the OAuth flow.

Google OAuth cannot complete until you create and configure your own Google Cloud credentials. The application is configured for it, but credentials are not included in this ZIP.

## 3. Start backend in VS Code
Open a terminal:
```bash
cd backend
mvn spring-boot:run
```
Backend URL: `http://localhost:8080`

On first startup, demo accounts and employee salary data are inserted if missing:
- Normal user: `employee@erp.com` / `Password@123`
- Admin: `admin@erp.com` / `Admin@123`

Change these demo passwords before any non-demo use.

## 4. Start frontend in a second VS Code terminal
```bash
cd frontend
npm install
npm run dev
```
Open `http://localhost:5173`.

## 5. API endpoints
- `POST /api/auth/login` – email/password login
- `GET /api/employees/me` – authenticated employee details
- `GET /api/salary/my-salary` – current salary summary
- `GET /api/salary/history` – authenticated employee salary history
- `GET /api/salary/{paymentId}/slip` – authenticated employee's PDF
- `GET /api/admin/overview` – ADMIN only
- Google OAuth start: `GET /oauth2/authorization/google`

## 6. Database design deliverable
See `docs/database-design.pdf` for conceptual class diagram, logical ORM mapping and implementation notes. Executable SQL files are in `database/`:
- `create_academic_erp.sql`
- `alter_academic_erp.sql`
- `insert_academic_erp.sql`

## 7. Testing
See `docs/test-plan.md` for a test checklist mapped to the project deliverables. Test Google OAuth only after adding valid Google Cloud credentials and registering the two Google email accounts.

## Important scope / limitations
This application implements the employee salary-history use case. The Admin role is included to satisfy the course-wide RBAC requirement and has a minimal admin overview; it is not a full payroll-management module. Do not use real payroll data in a demo. For production, add HTTPS, secret management, audit logging, account lockout, refresh-token rotation and formal payroll controls.
