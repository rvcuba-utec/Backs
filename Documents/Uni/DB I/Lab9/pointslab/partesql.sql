CREATE TABLE IF NOT EXISTS saldo_clientes(
    clienteid INTEGER PRIMARY KEY,
    total NUMERIC(10,2)
);

CREATE OR REPLACE FUNCTION fn_actualizar_saldo_cliente()
RETURNS TRIGGER AS $$
BEGIN
    INSERT INTO saldo_clientes (clienteid, total)
    SELECT o.clienteid, 0.00
    FROM ordenes o
    WHERE o.ordenid = NEW.ordenid
    ON CONFLICT (clienteid) DO NOTHING;

    UPDATE saldo_clientes
    SET total = total + (NEW.cantidad * NEW.preciounitario)
    WHERE clienteid = (SELECT o.clienteid FROM ordenes o WHERE o.ordenid = NEW.ordenid);

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE TRIGGER trg_detalle_ordenes_saldo
AFTER INSERT ON detalle_ordenes
FOR EACH ROW
EXECUTE FUNCTION fn_actualizar_saldo_cliente();