CREATE SEQUENCE position_seq
    START WITH 1
    INCREMENT BY 1;

CREATE TABLE position (
                          id BIGINT PRIMARY KEY DEFAULT nextval('position_seq'),
                          position_name VARCHAR(255),
                          commission_scheme_id BIGINT,

                          CONSTRAINT fk_position_commission_scheme
                              FOREIGN KEY (commission_scheme_id)
                                  REFERENCES commission_scheme (id)
                                  ON DELETE SET NULL
);

CREATE INDEX idx_position_commission_scheme_id
    ON position (commission_scheme_id);