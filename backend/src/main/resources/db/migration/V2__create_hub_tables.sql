CREATE TABLE hubs (
                      id BIGSERIAL PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      description TEXT,
                      member_count INT DEFAULT 0
);
