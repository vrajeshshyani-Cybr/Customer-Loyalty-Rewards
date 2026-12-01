# ARCHITECTURE
## Technology choices
- HTML5/CSS3: customer and factory admin pages.
- JavaScript: form submission, API calls and browser QR scanning when BarcodeDetector is available.
- Java 17 + Spring Boot: REST API, validation and transactional redemption.
- Spring Data JPA with H2 by default; MySQL driver included for deployment configuration.
- ZXing: QR image generation; Maven: build and dependency management.

## Flow
```text
Factory Admin -> Admin HTML/JS -> POST /api/admin/codes
                                      |
                               Spring Boot API
                                      |
                          UUID RewardCode rows + ZXing
                                      |
                               QR PNG for box
                                      |
Customer scans/enters code -> POST /api/redeem
                                      |
              validate unused code -> find/create customer
                                      |
                    add coins + mark code redeemed
                                      |
                       save RewardTransaction
                                      |
                    Customer balance / Admin reports
```

## Data model
- RewardCode: id, unique UUID code, productName, coins, redeemed, redeemedBy, createdAt, redeemedAt.
- Customer: id, name, unique mobile, cumulative coins, joinedAt.
- RewardTransaction: id, mobile, code, productName, coins, createdAt.

## API
- POST `/api/admin/codes` — generate a batch.
- GET `/api/codes/{code}/qr` — get QR PNG.
- POST `/api/redeem` — redeem a code once.
- GET `/api/customers/{mobile}` — balance and history.
- GET `/api/admin/summary` — dashboard totals.
- GET `/api/admin/codes` — inventory.
- GET `/api/admin/transactions` — latest claims.

## Security / production considerations
The server is authoritative; browser state does not determine reward validity. UUIDs and a unique database constraint prevent easy guessing and duplicate code creation. The redeemed flag is changed in a transaction. A production deployment should add authenticated admin authorization, row-level locking or atomic conditional updates for concurrent claims, rate limits, HTTPS, audit logs, privacy notice, retention controls and packaging tamper evidence.
