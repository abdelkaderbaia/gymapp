PRAGMA foreign_keys = ON;


CREATE TABLE IF NOT EXISTS members (
id INTEGER PRIMARY KEY AUTOINCREMENT,
first_name TEXT NOT NULL,
last_name TEXT NOT NULL,
phone TEXT,
email TEXT,
rfid_code TEXT UNIQUE,
created_at TEXT DEFAULT (datetime('now'))
);


CREATE TABLE IF NOT EXISTS memberships (
id INTEGER PRIMARY KEY AUTOINCREMENT,
member_id INTEGER NOT NULL,
type TEXT,
start_date TEXT NOT NULL,
end_date TEXT NOT NULL,
price REAL,
active INTEGER DEFAULT 1,
FOREIGN KEY(member_id) REFERENCES members(id) ON DELETE CASCADE
);


-- sample data
INSERT OR IGNORE INTO members (id, first_name, last_name, phone, email, rfid_code) VALUES (1, 'Ahmad', 'Ali', '055000000', 'ahmad@example.com', 'RFID-1001');
INSERT OR IGNORE INTO memberships (id, member_id, type, start_date, end_date, price, active) VALUES (1,1,'monthly','2025-07-01','2025-07-31',30.0,1);