CREATE SEQUENCE warranty_type_seq
    START WITH 1
    INCREMENT BY 1;


CREATE TABLE warranty_type (
                               id BIGINT PRIMARY KEY DEFAULT nextval('warranty_type_seq'),
                               type VARCHAR(50) NOT NULL
);