CREATE TABLE IF NOT EXISTS subscriber (
    id            INTEGER PRIMARY KEY AUTOINCREMENT,
    msisdn        VARCHAR(15) NOT NULL UNIQUE,
    balance       DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    status        VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    version       INTEGER NOT NULL DEFAULT 0,
    created_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS rating_rule (
    id                 INTEGER PRIMARY KEY AUTOINCREMENT,
    name               VARCHAR(50) NOT NULL,
    event_type         VARCHAR(10) NOT NULL,
    call_type          VARCHAR(20),
    time_window_start  TIME,
    time_window_end    TIME,
    price_per_unit     DECIMAL(8,4) NOT NULL,
    unit               VARCHAR(10) NOT NULL,
    priority           INTEGER NOT NULL DEFAULT 0,
    active             BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS invoice (
    id             INTEGER PRIMARY KEY AUTOINCREMENT,
    subscriber_id  INTEGER NOT NULL REFERENCES subscriber(id),
    period_start   DATE NOT NULL,
    period_end     DATE NOT NULL,
    total_amount   DECIMAL(12,2) NOT NULL,
    status         VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    UNIQUE(subscriber_id, period_start, period_end)
);

CREATE TABLE IF NOT EXISTS call_record (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    caller_id       INTEGER NOT NULL REFERENCES subscriber(id),
    callee_msisdn   VARCHAR(15) NOT NULL,
    start_time      BIGINT NOT NULL,
    duration        INTEGER NOT NULL,
    cost            DECIMAL(12,2),
    status          VARCHAR(20) NOT NULL,
    failure_reason  VARCHAR(50),
    rating_rule_id  INTEGER REFERENCES rating_rule(id),
    invoice_id      INTEGER REFERENCES invoice(id),
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS sms_record (
    id               INTEGER PRIMARY KEY AUTOINCREMENT,
    sender_id        INTEGER NOT NULL REFERENCES subscriber(id),
    recipient_msisdn VARCHAR(15) NOT NULL,
    sent_time        BIGINT NOT NULL,
    cost             DECIMAL(12,2),
    status           VARCHAR(20) NOT NULL,
    failure_reason   VARCHAR(50),
    rating_rule_id   INTEGER REFERENCES rating_rule(id),
    invoice_id       INTEGER REFERENCES invoice(id),
    created_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS data_session (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    subscriber_id   INTEGER NOT NULL REFERENCES subscriber(id),
    start_time      BIGINT NOT NULL,
    data_usage       BIGINT NOT NULL,
    cost            DECIMAL(12,2),
    status          VARCHAR(20) NOT NULL,
    failure_reason  VARCHAR(50),
    rating_rule_id  INTEGER REFERENCES rating_rule(id),
    invoice_id      INTEGER REFERENCES invoice(id),
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS balance_transaction (
    id             INTEGER PRIMARY KEY AUTOINCREMENT,
    subscriber_id  INTEGER NOT NULL REFERENCES subscriber(id),
    event_type     VARCHAR(10),
    event_id       INTEGER,
    amount         DECIMAL(12,2) NOT NULL,
    balance_after  DECIMAL(12,2) NOT NULL,
    type           VARCHAR(20) NOT NULL,
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS invoice_line_item (
    id           INTEGER PRIMARY KEY AUTOINCREMENT,
    invoice_id   INTEGER NOT NULL REFERENCES invoice(id),
    event_type   VARCHAR(10) NOT NULL,
    event_id     INTEGER NOT NULL,
    description  VARCHAR(255),
    amount       DECIMAL(12,2) NOT NULL

);



CREATE INDEX IF NOT EXISTS idx_call_caller_time ON call_record(caller_id, start_time);
CREATE INDEX IF NOT EXISTS idx_sms_sender_time  ON sms_record(sender_id, sent_time);
CREATE INDEX IF NOT EXISTS idx_data_sub_time    ON data_session(subscriber_id, start_time);
CREATE INDEX IF NOT EXISTS idx_balance_tx_subscriber ON balance_transaction(subscriber_id, created_at);