CREATE TABLE IF NOT EXISTS customers (id TEXT PRIMARY KEY, name TEXT NOT NULL, phone TEXT NOT NULL UNIQUE, telesom_phone TEXT, somtel_phone TEXT, pin_salt TEXT NOT NULL, pin_hash TEXT NOT NULL, created_at TEXT NOT NULL);
CREATE UNIQUE INDEX IF NOT EXISTS idx_customers_telesom_phone ON customers(telesom_phone);
CREATE UNIQUE INDEX IF NOT EXISTS idx_customers_somtel_phone ON customers(somtel_phone);
CREATE TABLE IF NOT EXISTS requests (id TEXT PRIMARY KEY, customer_id TEXT NOT NULL, customer_name TEXT NOT NULL, sender_number TEXT NOT NULL, receiver_number TEXT NOT NULL, from_provider TEXT NOT NULL, to_provider TEXT NOT NULL, currency TEXT NOT NULL, amount REAL NOT NULL, fee REAL NOT NULL, payout REAL NOT NULL, status TEXT NOT NULL DEFAULT 'received', created_at TEXT NOT NULL, FOREIGN KEY(customer_id) REFERENCES customers(id));
CREATE INDEX IF NOT EXISTS idx_requests_customer ON requests(customer_id,created_at);
CREATE TABLE IF NOT EXISTS commission_ledger (id INTEGER PRIMARY KEY AUTOINCREMENT, request_id TEXT NOT NULL UNIQUE, fee REAL NOT NULL, currency TEXT NOT NULL, created_at TEXT NOT NULL);

CREATE TABLE IF NOT EXISTS prepaid_requests (id TEXT PRIMARY KEY, customer_id TEXT NOT NULL, customer_name TEXT NOT NULL, airtime_provider TEXT NOT NULL, recipient_number TEXT NOT NULL, currency TEXT NOT NULL, amount REAL NOT NULL, payment_provider TEXT NOT NULL, payer_number TEXT NOT NULL, status TEXT NOT NULL DEFAULT 'received', created_at TEXT NOT NULL, FOREIGN KEY(customer_id) REFERENCES customers(id));
CREATE INDEX IF NOT EXISTS idx_prepaid_customer ON prepaid_requests(customer_id,created_at);
