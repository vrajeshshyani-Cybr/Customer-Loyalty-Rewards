# AI_LOG
Keep this log truthful and update it with the actual prompts, tests and corrections you perform.

## Key prompts / interactions
1. Requirements analysis: design a product-box customer loyalty system addressing purchase proof, fraud and factory monitoring. Outcome: one-time QR workflow and factory dashboard.
2. Frontend: create a responsive customer reward page in HTML/CSS. Outcome: landing page and redemption form.
3. QR generation: create unique product codes and QR PNGs. Outcome: UUID codes generated server-side with ZXing.
4. Fraud prevention: prevent repeated redemption. Outcome: database uniqueness, redeemed flag and transactional endpoint.
5. Customer accounts: associate repeat claims by mobile. Outcome: cumulative coin balance per mobile.
6. Admin panel: show customers, code inventory, redeemed state and reward claims. Outcome: dashboard and inventory tables.
7. Reward value: show conversion of 10 coins to ₹1. Outcome: customer confirmation shows coin and rupee equivalent.
8. Review mistake #1 — Client-side trust: a browser-only validity check would be editable and unsafe. Noticed during security review; fixed by making the Java API authoritative for code validation and redemption state.
9. Review mistake #2 — Concurrent requests: a simple check/update without a transaction could allow near-simultaneous redemption attempts. Noticed while reviewing the redemption flow; added a transactional boundary. For high-volume production, add pessimistic row locking or an atomic conditional update and a concurrency test.
10. Documentation: generate assumptions, architecture and test plan. Outcome: repository documentation created.

## Validation to perform and record
- Run `mvn test` and record output.
- Generate multiple codes and verify they are unique.
- Redeem a code, then try it again and record the rejection.
- Redeem two different codes using the same mobile and verify the balance accumulates.
- Test an unknown code and invalid mobile number.
- Record date, Java version, browser, pass/fail results and fixes.
