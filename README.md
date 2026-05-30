# Student Record Management System

A JavaFX, JDBC, and PostgreSQL CRUD application for managing student records.

## Database Setup

Create the database and table in PostgreSQL:

```sql
CREATE DATABASE studentdb;

CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(50) NOT NULL,
    year_level VARCHAR(20) NOT NULL
);
```

## Configuration

The app uses these defaults:

- URL: `jdbc:postgresql://localhost:5432/studentdb`
- User: `postgres`
- Password: `your_password`

Override them with environment variables:

```bash
export STUDENTDB_URL="jdbc:postgresql://localhost:5432/studentdb"
export STUDENTDB_USER="postgres"
export STUDENTDB_PASSWORD="your_password"
```

## Run

```bash
mvn javafx:run
```
