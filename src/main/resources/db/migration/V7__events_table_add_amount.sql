ALTER TABLE events
    ADD COLUMN amount NUMERIC(19, 2) NOT NULL DEFAULT 0.00;

CREATE INDEX idx_events_amount ON events(amount);
CREATE INDEX idx_events_amount_action ON events(amount, action);
