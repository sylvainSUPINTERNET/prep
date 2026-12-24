ALTER TABLE events
    ADD COLUMN action VARCHAR(255) NOT NULL;

CREATE INDEX idx_events_action ON events(action);
