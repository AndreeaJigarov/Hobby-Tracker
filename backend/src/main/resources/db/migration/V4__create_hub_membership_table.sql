CREATE TABLE hub_memberships (
                                 id BIGSERIAL PRIMARY KEY,
                                 user_id BIGINT NOT NULL,
                                 hub_id BIGINT NOT NULL,
                                 joined_at TIMESTAMP DEFAULT NOW(),
                                 CONSTRAINT fk_hub FOREIGN KEY (hub_id) REFERENCES hubs(id),
                                 CONSTRAINT unique_user_hub UNIQUE (user_id, hub_id)
);
