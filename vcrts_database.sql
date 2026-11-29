CREATE DATABASE IF NOT EXISTS vcrts_db;

USE vcrts_db;

-- Accepted Jobs
CREATE TABLE IF NOT EXISTS jobs (
    job_id VARCHAR(45) NOT NULL,
    client_id VARCHAR(45) NOT NULL,
    job_priority INT NOT NULL,
    job_duration VARCHAR(45) NOT NULL,
    job_deadline DATE NOT NULL,
    submit_time DATETIME NOT NULL,
    PRIMARY KEY (job_id)
);

-- Accepted Vehicles
CREATE TABLE IF NOT EXISTS vehicles (
    vehicle_id INT NOT NULL AUTO_INCREMENT,
    owner_id VARCHAR(45) NOT NULL,
    license_plate VARCHAR(45) NOT NULL,
    vehicle_type VARCHAR(45) NOT NULL,
    vehicle_model VARCHAR(45) NOT NULL,
    residency_time VARCHAR(45) NOT NULL,
    submit_time DATETIME NOT NULL,
    PRIMARY KEY (vehicle_id)
);
