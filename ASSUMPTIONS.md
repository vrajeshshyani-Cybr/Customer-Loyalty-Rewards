# ASSUMPTIONS
1. Purchase proof: every physical product box contains a QR code with a server-generated UUID, created by the factory admin and associated with product name and coin value.
2. Each QR code is redeemable once. The backend checks and marks it redeemed within a database transaction; code strings have a database uniqueness constraint.
3. A 10-digit mobile number identifies a returning customer. Name is collected on redemption. This is a practical demo identity, not strong identity verification.
4. Coin conversion is 10 coins = ₹1, following the previously described project concept. It is displayed as an equivalent value only; this assignment does not define cash-out.
5. The factory admin chooses coins per product and quantity (1–500) when generating a batch.
6. H2 file database is the default for simple local execution; MySQL can be configured using environment variables.
7. Admin routes are open in this assessment demo for easy evaluation. Production must add authenticated roles and audit logs.
8. A copied code can still be claimed by the first person who redeems it. Tamper-evident packaging, anomaly monitoring and support are further production controls.
9. Camera QR scanning depends on browser support and HTTPS/localhost. Manual code entry remains available.
10. Reward redemption into cash, discounts or products is outside the assignment scope because no redemption rules were supplied.
