# eBedel

Somali-first customer portal for requesting Telesom ↔ Somtel mobile-money transfers.

## Customer login
- Register with name, phone number and a six-digit PIN.
- Login with phone and PIN. No SMS OTP is sent and no SMS fee is incurred.
- PINs are salted and hashed using PBKDF2-SHA-256 (150,000 iterations); they are never stored as plain text.
- Login sessions are signed by the Worker and expire after seven days.

## Transfer rules
- Same-currency only: USD→USD and SLSH→SLSH.
- Commission is 2%; payout is 98%.
- Transfers are manually verified and sent by the operator. The website does not transfer money automatically.
- Customers can view only their own requests.

## Cloudflare deployment
1. Create a D1 database, e.g. `ebedel-db`.
2. Run `wrangler d1 execute ebedel-db --remote --file=schema.sql`.
3. Put the real D1 ID in `wrangler.toml`.
4. Configure secrets: `wrangler secret put JWT_SECRET` and `wrangler secret put ADMIN_TOKEN`. Use long random secrets; never commit them.
5. Deploy API: `wrangler deploy`.
6. Deploy static files `index.html`, `styles.css`, and `app.js` to Cloudflare Pages and route `/api/*` to the Worker. Set `ALLOWED_ORIGIN` to the exact Pages origin before production.

## Before public launch
Configure HTTPS, rate-limit login attempts at the edge, add a secure admin session instead of a shared token, test database migrations and backup/restore, and review privacy/legal requirements. Never ask customers to share their PIN with staff.
