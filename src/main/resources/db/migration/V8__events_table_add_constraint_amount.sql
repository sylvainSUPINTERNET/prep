ALTER TABLE events
    ADD CONSTRAINT amount CHECK (amount >= 0.00);