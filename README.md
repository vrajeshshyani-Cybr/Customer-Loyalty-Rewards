# Perkly — Customer Loyalty Rewards System

A Java/Spring Boot loyalty website for physical products sold in boxes. Factory staff generate unique QR codes; customers scan or enter a code to collect coins. Each code can be redeemed once.

## Features
- Customer enters name, mobile and product code; optional camera QR scanning in supported browsers.
- Returning customers accumulate coins using their mobile number.
- Admin generates 1–500 unique UUID QR codes per product batch, chooses coins per product, and downloads QR images for packaging.
- Admin monitors customers, codes generated, redeemed codes, coins issued and recent claims.
- Server-side one-time redemption check; unique database constraint; transactional redemption.
- Conversion shown as 10 coins = ₹1.

## Stack
HTML5, CSS3, JavaScript, Java 17, Spring Boot 3, Spring Data JPA, H2 (default), MySQL driver, ZXing, Maven.

## Requirements
JDK 17+, Maven 3.8+, modern browser.

## Run
1. Extract the ZIP and open a terminal in the project root.
2. Run `mvn spring-boot:run`.
3. Visit `http://localhost:8080` for customers.
4. Visit `http://localhost:8080/admin.html` for the factory dashboard.
5. Generate a batch, download a QR image, then redeem its code from the customer page.

H2 console for local development: `http://localhost:8080/h2-console`; JDBC URL `jdbc:h2:file:./data/loyaltydb`, username `sa`, blank password.

## MySQL configuration
Create a database `loyalty_rewards`, then set environment variables before `mvn spring-boot:run`.

Windows PowerShell:
```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/loyalty_rewards"
$env:DB_USERNAME="your_username"
$env:DB_PASSWORD="your_password"
mvn spring-boot:run
```
Linux/macOS:
```bash
export DB_URL="jdbc:mysql://localhost:3306/loyalty_rewards"
export DB_USERNAME="your_username"
export DB_PASSWORD="your_password"
mvn spring-boot:run
```
Never commit real credentials; `.env.example` contains placeholders only.

## API endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/admin/codes` | Generate product QR code batch |
| GET | `/api/codes/{code}/qr` | Get QR PNG |
| POST | `/api/redeem` | Redeem one-time code |
| GET | `/api/customers/{mobile}` | Customer balance/history |
| GET | `/api/admin/summary` | Dashboard totals |
| GET | `/api/admin/codes` | Code inventory |
| GET | `/api/admin/transactions` | Recent claims |

Generate request example: `{"productName":"Toy Car Series A","coins":20,"quantity":5}`

Redeem request example: `{"name":"Aarav Patel","mobile":"9876543210","code":"paste-generated-uuid-here"}`

## Repository documents
- `ASSUMPTIONS.md` — decisions where the brief is open-ended.
- `AI_LOG.md` — prompts, AI review mistakes and corrections; update with your actual work.
- `ARCHITECTURE.md` — stack, data model, diagram and security notes.
- `TEST_PLAN.md` — manual tests; record actual results before submission.

## Important limitations before public deployment
The assignment demo admin endpoints are open and must be protected with authentication before deployment. Add row-level locking/atomic updates for high concurrency, rate limiting, audit logging, HTTPS, privacy and retention controls. A copied genuine code can be claimed by the first person who uses it; tamper-evident packaging and fraud monitoring are recommended. Camera access requires HTTPS or localhost and browser support; manual code entry is available.

## GitHub submission
Create one public repository, push source and documentation, and use regular meaningful commits (not one final commit). Add a deployed URL here if available. Complete the test results before submission.
