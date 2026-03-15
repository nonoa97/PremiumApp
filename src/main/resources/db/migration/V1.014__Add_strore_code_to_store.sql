ALTER TABLE store
    ADD COLUMN store_code VARCHAR(255);

ALTER TABLE store
    ADD CONSTRAINT uk_store_store_code UNIQUE (store_code);