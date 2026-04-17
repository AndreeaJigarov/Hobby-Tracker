ALTER TABLE tasks
    ADD COLUMN completed_at TIMESTAMP WITHOUT TIME ZONE;

UPDATE tasks SET completed_at = NOW() WHERE status = 'DONE' AND completed_at IS NULL;

