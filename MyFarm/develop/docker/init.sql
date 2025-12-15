-- Táblák létrehozása ha még nincsenek

CREATE TABLE IF NOT EXISTS parcels
(
    id SERIAL PRIMARY KEY,
    name VARCHAR(255),
    crop_type VARCHAR(255),
    area_ha DOUBLE PRECISION
);

CREATE TABLE IF NOT EXISTS vehicles
(
    id SERIAL PRIMARY KEY,
    brand VARCHAR(255),
    model VARCHAR(255),
    vehicle_type VARCHAR(255),
    year INTEGER,
    purchase_date DATE,
    last_maintenance DATE,
    need_repair BOOLEAN
);

CREATE TABLE IF NOT EXISTS works
(
    id SERIAL PRIMARY KEY,
    work_type VARCHAR(255),
    created_by VARCHAR(255),
    done_by VARCHAR(255),
    start_time TIMESTAMP,
    end_time TIMESTAMP,
    parcel_id BIGINT,
    vehicle_id BIGINT,
    done BOOLEAN
);



--  Minta adatok

INSERT INTO parcels (name, crop_type, area_ha)
SELECT 'CornField - 10', 'Corn', 15
WHERE NOT EXISTS (SELECT 1 FROM parcels WHERE name = 'CornField - 10');

INSERT INTO parcels (name, crop_type, area_ha)
SELECT 'MayField - 1b', 'Wheat', 8
WHERE NOT EXISTS (SELECT 1 FROM parcels WHERE name = 'MayField - 1b');

INSERT INTO vehicles (brand, model, vehicle_type, year, purchase_date, last_maintenance, need_repair)
SELECT 'John Deere', '6155R', 'Tractor', 2020, '2020-05-10', '2023-11-01', false
WHERE NOT EXISTS (SELECT 1 FROM vehicles WHERE model = '6155R');

INSERT INTO vehicles (brand, model, vehicle_type, year, purchase_date, last_maintenance, need_repair)
SELECT 'Claas', 'Lexion 600', 'Harvester', 2018, '2019-03-15', '2023-08-20', true
WHERE NOT EXISTS (SELECT 1 FROM vehicles WHERE model = 'Lexion 600');