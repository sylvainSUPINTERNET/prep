ALTER TABLE events
    ADD COLUMN account_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_events_account
        FOREIGN KEY (account_id) REFERENCES account(id);

CREATE INDEX idx_events_account_id ON events(account_id);
