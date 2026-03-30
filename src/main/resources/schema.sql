CREATE DATABASE event_management_db;

DROP TABLE IF EXISTS event_attendees CASCADE;
DROP TABLE IF EXISTS event_attendee CASCADE;
DROP TABLE IF EXISTS events CASCADE;
DROP TABLE IF EXISTS attendees CASCADE;
DROP TABLE IF EXISTS venues CASCADE;

CREATE TABLE venues (
                        venue_id SERIAL PRIMARY KEY,
                        venue_name VARCHAR(150) NOT NULL,
                        location VARCHAR(255) NOT NULL
);

CREATE TABLE events (
                        event_id SERIAL PRIMARY KEY,
                        event_name VARCHAR(150) NOT NULL,
                        event_date DATE NOT NULL,
                        venue_id INT NOT NULL,
                        CONSTRAINT fk_events_venue
                            FOREIGN KEY (venue_id)
                                REFERENCES venues(venue_id)
                                ON DELETE RESTRICT
                                ON UPDATE CASCADE
);

CREATE TABLE attendees (
                           attendee_id SERIAL PRIMARY KEY,
                           attendee_name VARCHAR(150) NOT NULL,
                           email VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE event_attendee (
                                attendee_id INT NOT NULL,
                                event_id INT NOT NULL,
                                PRIMARY KEY (attendee_id, event_id),
                                CONSTRAINT fk_event_attendee_attendee
                                    FOREIGN KEY (attendee_id)
                                        REFERENCES attendees(attendee_id)
                                        ON DELETE CASCADE
                                        ON UPDATE CASCADE,
                                CONSTRAINT fk_event_attendee_event
                                    FOREIGN KEY (event_id)
                                        REFERENCES events(event_id)
                                        ON DELETE CASCADE
                                        ON UPDATE CASCADE
);

INSERT INTO venues (venue_name, location) VALUES
                                              ('Olympia Hall', 'Phnom Penh'),
                                              ('Diamond Center', 'Siem Reap'),
                                              ('City Conference Room', 'Battambang');

INSERT INTO events (event_name, event_date, venue_id) VALUES
                                                          ('Tech Seminar 2026', '2026-04-10', 1),
                                                          ('Business Networking Night', '2026-04-15', 2),
                                                          ('Spring Workshop', '2026-04-20', 3);

INSERT INTO attendees (attendee_name, email) VALUES
                                                 ('John Doe', 'john@example.com'),
                                                 ('Sara Kim', 'sara@example.com'),
                                                 ('David Chan', 'david@example.com');

INSERT INTO event_attendee (attendee_id, event_id) VALUES
                                                       (1, 1),
                                                       (2, 1),
                                                       (2, 2),
                                                       (3, 3);