CREATE SEQUENCE commission_scheme_seq
    START WITH 1
    INCREMENT BY 1;

CREATE TABLE commission_scheme (
                                   id BIGINT PRIMARY KEY DEFAULT nextval('commission_scheme_seq'),
                                   name VARCHAR(255)
);