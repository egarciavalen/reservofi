-- Es necesario crear primero la extensión
CREATE EXTENSION btree_gist;

-- Se crea una constraint usando gist (comparación de intervalos) y se busca que las fechas no se solapen
ALTER TABLE reserva
    ADD CONSTRAINT evitar_solape
    EXCLUDE USING gist (
        id_puesto WITH =,
        tsrange(fecha_inicio, fecha_fin, '[)') WITH &&
    );
