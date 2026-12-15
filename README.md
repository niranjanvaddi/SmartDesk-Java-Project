SmartDesk – Helpdesk Management System

Project Overview

SmartDesk is a Java-based Helpdesk Management System designed to simplify ticket management and user support operations.

Features

- View Tickets
- Create Tickets
- Update Tickets
- Assign Tickets
- Delete Tickets
- View Users
- MySQL Database Integration
- Java Swing Graphical User Interface

Technologies Used

- Java
- Java Swing
- MySQL
- JDBC
- MySQL Connector/J

Project Structure

SmartDesk Project/
├── src/
├── lib/
├── README.md
└── .gitignore

Database Configuration

Create a "db.properties" file in the project root directory.

Configure your local MySQL connection using:

db.url=jdbc:mysql://localhost:3306/smartdesk
db.username=root
db.password=YOUR_MYSQL_PASSWORD

Do not upload "db.properties" or expose database credentials.

How to Run

1. Install Java JDK.
2. Install MySQL Server.
3. Create the "smartdesk" database and required tables.
4. Configure "db.properties".
5. Place MySQL Connector/J inside the "lib" folder.
6. Compile the Java source files:

javac -cp ".;lib\mysql-connector-j-26.10.0.jar" src\*.java

7. Launch the application:

java -cp ".;lib\mysql-connector-j-26.10.0.jar;src" SmartDeskDashboard

Author

Niranjan Vaddi

Project

SmartDesk – Helpdesk Management System