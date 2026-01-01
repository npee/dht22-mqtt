CREATE TABLE IF NOT EXISTS telemetry_reading (
    id BIGSERIAL PRIMARY KEY,
    device_id TEXT NOT NULL,
    ts TIMESTAMPTZ NOT NULL,
    temp_c NUMERIC(5,2),
    humidity NUMERIC(5,2),
    received_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_telemetry_device_ts
    ON telemetry_reading (device_id, ts DESC);