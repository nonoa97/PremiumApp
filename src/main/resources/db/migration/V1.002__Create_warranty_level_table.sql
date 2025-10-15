
CREATE SEQUENCE warranty_level_seq
    START WITH 1
    INCREMENT BY 1;

CREATE TABLE warranty_level (
                                id BIGINT PRIMARY KEY DEFAULT nextval('warranty_level_seq'),
                                level VARCHAR(50) NOT NULL
);
