ALTER TABLE tasks ADD COLUMN hub_id BIGINT;
ALTER TABLE tasks ADD COLUMN user_id BIGINT;


ALTER TABLE tasks ADD CONSTRAINT fk_tasks_hub FOREIGN KEY (hub_id) REFERENCES hubs (id);
ALTER TABLE tasks ADD CONSTRAINT fk_tasks_user FOREIGN KEY (user_id) REFERENCES users (id);
