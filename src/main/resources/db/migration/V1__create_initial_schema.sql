CREATE TABLE ships (
    id UUID PRIMARY KEY,
    imo VARCHAR(7) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    flag VARCHAR(60) NOT NULL,
    vessel_type VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE port_calls(
    id UUID PRIMARY KEY,
    ship_id UUID NOT NULL,
    port_name VARCHAR(120) NOT NULL,
    eta TIMESTAMP NOT NULL,
    ata TIMESTAMP,
    etd TIMESTAMP NOT NULL,
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_port_calls_ship
        FOREIGN KEY (ship_id) REFERENCES ships(id),

    CONSTRAINT chk_port_call_dates
        CHECK (etd >= eta)
);

CREATE TABLE cargo_operations(
    id UUID PRIMARY KEY,
    port_call_id UUID NOT NULL,
    operation_type VARCHAR(30) NOT NULL,
    description VARCHAR(255) NOT NULL,
    quantity DECIMAL(12,2) NOT NULL,
    unit VARCHAR(20) NOT NULL,
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_operations_port_call
        FOREIGN KEY (port_call_id) REFERENCES port_calls(id),

    CONSTRAINT chk_operation_quantity
        CHECK (quantity > 0)
);

CREATE TABLE operation_events(
    id UUID PRIMARY KEY,
    operation_id UUID NOT NULL,
    previous_status VARCHAR(30),
    new_status VARCHAR(30) NOT NULL,
    notes VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_events_operation
        FOREIGN KEY (operation_id) REFERENCES cargo_operations(id)
);

CREATE INDEX idx_port_calls_ship_id
    ON port_calls(ship_id);

CREATE INDEX idx_port_calls_status
    ON port_calls(status);

CREATE INDEX idx_operations_port_call_id
    ON cargo_operations(port_call_id);