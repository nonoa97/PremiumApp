CREATE SEQUENCE warranty_seq
    START WITH 1
    INCREMENT BY 1;

CREATE TABLE warranty (
                          id BIGINT PRIMARY KEY DEFAULT nextval('warranty_seq'),

                          price INT NOT NULL,
                          is_corporate BOOLEAN NOT NULL,
                          multiplier INT NOT NULL,

                          price_range_id BIGINT,
                          warranty_level_id BIGINT,
                          warranty_type_id BIGINT,

                          CONSTRAINT fk_warranty_price_range
                              FOREIGN KEY (price_range_id)
                                  REFERENCES price_range (id)
                                  ON DELETE SET NULL,

                          CONSTRAINT fk_warranty_warranty_level
                              FOREIGN KEY (warranty_level_id)
                                  REFERENCES warranty_level (id)
                                  ON DELETE SET NULL,

                          CONSTRAINT fk_warranty_warranty_type
                              FOREIGN KEY (warranty_type_id)
                                  REFERENCES warranty_type (id)
                                  ON DELETE SET NULL
);

CREATE INDEX idx_warranty_price_range_id
    ON warranty(price_range_id);

CREATE INDEX idx_warranty_warranty_level_id
    ON warranty(warranty_level_id);

CREATE INDEX idx_warranty_warranty_type_id
    ON warranty(warranty_type_id);
