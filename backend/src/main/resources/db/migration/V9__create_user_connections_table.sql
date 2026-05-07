CREATE TABLE user_connections (
    id BIGSERIAL PRIMARY KEY,
    requester_id BIGINT NOT NULL,
    target_id BIGINT NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT NOW(),
    CONSTRAINT fk_user_connections_requester FOREIGN KEY (requester_id) REFERENCES users(id),
    CONSTRAINT fk_user_connections_target FOREIGN KEY (target_id) REFERENCES users(id),
    CONSTRAINT uq_user_connections_requester_target UNIQUE (requester_id, target_id),
    CONSTRAINT chk_user_connections_no_self CHECK (requester_id <> target_id)
);

