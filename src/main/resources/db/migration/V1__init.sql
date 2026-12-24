CREATE TABLE account (
    id         BIGSERIAL PRIMARY KEY,
    owner      VARCHAR(255)   NOT NULL,
    balance    NUMERIC(19, 2) NOT NULL DEFAULT 0,
    created_at TIMESTAMPTZ    NOT NULL DEFAULT now()
);
