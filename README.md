# Event Management System (Java)

A console-based Event Management System developed using Java, JDBC and MySQL.

## Technologies Used
- Java
- JDBC
- MySQL
- Object-Oriented Programming
- Eclipse IDE

## Features
- User registration and login
- View available events
- Add, update and delete events
- Event management using DAO pattern
- MySQL database connectivity

## Project Structure
```text
EventManagement/
├── src/
├── lib/
├── .gitignore
├── .env.example
└── README.md
```

## Database Configuration

1. Install MySQL.
2. Create a database named `event_management`.
3. Execute the SQL scripts provided in the project.
4. Configure the following environment variables:

   - DB_URL
   - DB_USERNAME
   - DB_PASSWORD

5. Add MySQL Connector/J to the project build path.
6. Run the main Java class.

## Security
Database credentials are managed through environment variables and are not included in this repository.

## Author
Akshaykumar M