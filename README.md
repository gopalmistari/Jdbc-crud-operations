# JDBC CRUD Operations (Core Java & MySQL)

A Core Java application demonstrating database connectivity and full CRUD (Create, Read, Update, Delete) operations with MySQL using both `Statement` and `PreparedStatement` interfaces.

## Tech Stack
* **Language:** Java 8
* **Database:** MySQL 8.0
* **API:** JDBC (Java Database Connectivity)
* **IDE:** Eclipse

## Project Structure
* `com.jdbc.statement` — CRUD operations implemented using the `Statement` interface (InsertData, FetchData, UpdateData, DeleteData).
* `com.jdbc.preparedstatement` — Parameterized and SQL-injection safe CRUD operations using `PreparedStatement` (JDBC_PreparedStatement, RetrivePreparedStatement, UpdatePreparedStatement, DeletePreparedStatement).

## How to Run Locally
1. Clone the repository:
   ```bash
   git clone https://github.com
   ```
2. Import the project into Eclipse / IntelliJ IDEA and ensure the MySQL Connector JAR (compatible with MySQL 8.0) is added to the build path.
3. Update your local MySQL database URL, username, and password in `GeneralConnection.java` and the respective classes.
4. Run any of the individual classes (`main` method included in each) to execute the operations.
5.
