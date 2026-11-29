ALTER TABLE port_calls
DROP CONSTRAINT fk_port_calls_ship;

ALTER TABLE port_calls
    ADD CONSTRAINT fk_port_calls_ship
        FOREIGN KEY (ship_id)
            REFERENCES ships(id)
            ON DELETE RESTRICT;