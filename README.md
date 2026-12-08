# Employee Management System

Spring Boot 4.1 (Java 17+), Spring Data JPA, Bean Validation, H2 / MySQL, HTML + Bootstrap + JS.
Live Website : https://employee-management-system-production-84488825.up.railway.app/

## Run in Spring Tools for Eclipse
1. Unzip the project.
2. File > Import > Maven > Existing Maven Projects > select the `employee-management-system` folder.
3. Wait for Maven to download dependencies (internet needed the first time).
4. Right-click the project > Run As > Spring Boot App.
5. Open http://localhost:8080 (Bootstrap loads from a CDN, so stay online).

Command line alternative (needs Maven installed): `mvn spring-boot:run`

## Database
- Default: H2 file database in `./data`. Console: http://localhost:8080/h2-console,
  JDBC URL `jdbc:h2:file:./data/empdb`, user `sa`, empty password.
- MySQL: edit `application-mysql.properties`, then set the active profile to `mysql`
  (Run Configurations > Spring Boot > Profile).

## REST API
| Method | URL | Success |
|---|---|---|
| POST | /api/v1/employees | 201 |
| GET | /api/v1/employees | 200 |
| GET | /api/v1/employees/{empNo} | 200 |
| PUT | /api/v1/employees/{empNo} | 200 |
| DELETE | /api/v1/employees/{empNo} | 204 |
| GET | /api/v1/employees/reports/prefix?letter=A | 200 |
| GET | /api/v1/employees/reports/experience?years=5 | 200 |
| GET | /api/v1/employees/reports/salary?minSalary=50000 | 200 |

Errors: 400 for invalid input, 404 for an unknown empNo.

Sample body:

    {"empName": "Asha", "doj": "2021-04-01", "gender": "FEMALE", "bsalary": 50000}

## Structure
`controller` > `service` > `repository` > `entity`, with `dto`, `exception` and `config`.
The frontend is in `src/main/resources/static`.

## Notes
- Experience report: returns employees whose DoJ is strictly before today minus N years
  (`findByDojBefore`), so someone joining exactly N years ago today is not included.
- Sample rows are added when the table is empty; set `app.seed-data=false` to disable.


H2 database :  https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223611.png

Dashboard :  https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223642.png

Add Employee : https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223654.png

Edit Employee : https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223719.png

Delete Employee : https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223734.png

Employee list : https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223750.png

Search by ID : https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223803.png

Prefix : https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223819.png

Experience : https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223831.png

Min Salary : https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223947.png


## Project Screenshots

### 1. H2 Database
![H2 Database](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223611.png)

### 2. Dashboard
![Dashboard](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223642.png)

### 3. Add Employee
![Add Employee](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223654.png)

### 4. Edit Employee
![Edit Employee](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223719.png)

### 5. Delete Employee
![Delete Employee](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223734.png)

### 6. Employee List
![Employee List](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223750.png)

### 7. Search by ID
![Search by ID](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223803.png)

### 8. Search by Prefix
![Prefix Search](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223819.png)

### 9. Experience Report
![Experience Report](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223831.png)

### 10. Minimum Salary Report
![Minimum Salary](https://github.com/Ashwinkk040/Employee-Management-System/blob/main/Screenshot%202026-11-30%20223947.png)

