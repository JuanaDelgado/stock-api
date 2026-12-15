CREATE TABLE categorias (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL UNIQUE,
    descripcion VARCHAR(255)
);

CREATE TABLE depositos (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL UNIQUE,
    direccion VARCHAR(255)
);

CREATE TABLE productos (
    id BIGSERIAL PRIMARY KEY,
    sku VARCHAR(30) NOT NULL UNIQUE,
    nombre VARCHAR(120) NOT NULL,
    descripcion VARCHAR(255),
    precio NUMERIC(12, 2) NOT NULL CHECK (precio > 0),
    stock_minimo INTEGER NOT NULL DEFAULT 0 CHECK (stock_minimo >= 0),
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    categoria_id BIGINT NOT NULL REFERENCES categorias(id)
);

CREATE TABLE stock (
    id BIGSERIAL PRIMARY KEY,
    producto_id BIGINT NOT NULL REFERENCES productos(id),
    deposito_id BIGINT NOT NULL REFERENCES depositos(id),
    cantidad INTEGER NOT NULL CHECK (cantidad >= 0),
    version BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT uq_stock_producto_deposito UNIQUE (producto_id, deposito_id)
);

CREATE TABLE movimientos (
    id BIGSERIAL PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL,
    producto_id BIGINT NOT NULL REFERENCES productos(id),
    deposito_origen_id BIGINT REFERENCES depositos(id),
    deposito_destino_id BIGINT REFERENCES depositos(id),
    cantidad INTEGER NOT NULL CHECK (cantidad > 0),
    fecha TIMESTAMP NOT NULL,
    motivo VARCHAR(255)
);

CREATE INDEX idx_movimientos_producto_fecha ON movimientos (producto_id, fecha);