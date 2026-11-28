# eBedel

A Somali-first web service for requesting Telesom ↔ Somtel mobile-money transfers.

## Transfer rules
- Same-currency transfers only: USD to USD or SLSH to SLSH.
- Service commission: 2% of the requested amount.
- Net payout: 98% of the requested amount.
- Transfers are manually verified and sent by the operator. The website does not move money automatically.

## Planned components
- Customer transfer request form and request tracking.
- Admin request queue with received, verified, sending, completed, and rejected statuses.
- Commission ledger, separated by currency for accounting.
- USSD dialer handoff for the four owner-supplied Telesom/Somtel codes.

## Status
Repository setup started. Deployment, Cloudflare Worker API, D1 database, and secure admin authentication still need to be configured and tested before launch.
