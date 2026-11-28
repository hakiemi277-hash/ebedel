ALTER TABLE customers ADD COLUMN telesom_phone TEXT;
ALTER TABLE customers ADD COLUMN somtel_phone TEXT;
CREATE UNIQUE INDEX IF NOT EXISTS idx_customers_telesom_phone ON customers(telesom_phone);
CREATE UNIQUE INDEX IF NOT EXISTS idx_customers_somtel_phone ON customers(somtel_phone);
