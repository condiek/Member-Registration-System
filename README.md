# Member Registration System

A Spring Boot application for managing members, their next-of-kin, and dependants. Supports registering members with multiple dependants and retrieving member data.

## Features
- Register members with unique **national ID** and **phone number**
- Add **next-of-kin** information
- Add multiple **dependants**
- Input validation with `Jakarta Validation`
- JPA/Hibernate integration with MySQL

## Technologies
Java 17, Spring Boot 4.0.3, Spring Data JPA, Hibernate 7.2.4, MySQL 8, Lombok, Maven

## Database Setup
Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/member_reg_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=xxxxxx
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
