CREATE TABLE events (
    id         BIGSERIAL PRIMARY KEY,
    event_id   UUID           NOT NULL,
    status     VARCHAR(255),
    created_at TIMESTAMPTZ    NOT NULL DEFAULT now()
);
