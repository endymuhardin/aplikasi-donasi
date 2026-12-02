create table donatur(
    id UUID DEFAULT uuidv7() PRIMARY KEY,
    username VARCHAR(50) UNIQUE not null,
    fullname VARCHAR(200) not null,
    email VARCHAR(100) UNIQUE not null,
    address VARCHAR(500),
    mobile_phone VARCHAR(50) UNIQUE not null
);