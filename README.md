# eBedel

Somali-first customer portal for requesting Telesom ↔ Somtel mobile-money transfers.

## Customer login
- Register with full name, Telesom number (063) and Somtel number (065).
- Login with the same two registered numbers. No SMS OTP or PIN is currently used.
- Each phone number is unique across customer accounts; repeat registrations are rejected.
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

## PREPAID
- Customers can request Telesom or Somtel airtime for a valid network number.
- Payment can be initiated from the customer's registered Telesom or Somtel number using the configured eBedel collection number and USSD code.
- Prepaid orders are stored separately from money-transfer requests and are visible in the admin dashboard with statuses: received, verified, completed, rejected.
- Airtime fulfillment is manual after payment verification. No automatic airtime gateway is connected.
