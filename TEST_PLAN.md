# TEST PLAN
Run locally and fill in actual pass/fail results and date before submission.
| ID | Test | Expected result |
|---|---|---|
| T01 | Generate one product code | Unique UUID and QR PNG created |
| T02 | Generate batch of 10 | Ten distinct codes returned |
| T03 | Open QR URL | PNG image loads |
| T04 | Redeem unused code with valid name/mobile | Coins credited and success shown |
| T05 | Redeem same code again | Server rejects as already redeemed |
| T06 | Submit random code | Server rejects invalid code |
| T07 | Submit invalid mobile | Browser/API rejects input |
| T08 | Redeem second code with same mobile | Existing balance increases |
| T09 | Refresh admin dashboard | Customer, code and coin totals update |
| T10 | Check inventory after redemption | Code shows Redeemed |
| T11 | GET customer endpoint | Balance and transaction history returned |
| T12 | Restart application | H2 file database retains records |

Results to complete: test date, Java version, browser, Maven result, passed/failed counts, issues fixed.
