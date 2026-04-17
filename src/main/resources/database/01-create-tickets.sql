CREATE TABLE Tickets(
    id uuid PRIMARY KEY,
    price numeric,
    event_id uuid references Events (id)
);