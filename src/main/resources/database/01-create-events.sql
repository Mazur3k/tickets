CREATE TYPE EventType AS ENUM ('MOVIE', 'CONCERT');

CREATE TABLE Events(
    id uuid primary key,
    name varchar(50),
    eventType EventType
);