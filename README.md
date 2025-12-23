# CEO - Spring Kata

## Overview

Welcome here. This is a specific Kata developed to let you express all the expertise you have on a Spring/SpringBoot stack.
Or more generally in a project with the latest framework versions. 
You'll navigate to some SpringBoot and JPA/Hibernate problems, messy tests, custom queries etc.

## Requirements

- A computer
- IDE to develop Java, choose the best that fit you (you'll more efficient)
- A JDK 17+ (prefer the last one)
- Internet access (get the repo, download the dependencies, etc.)

## Technologies Used

The project makes use of the following technologies:

- **[Jakarta EE](https://projects.eclipse.org/projects/ee4j)**: For enterprise-ready Java application development
- **[Spring Data JPA](https://spring.io/projects/spring-data-jpa)**: For data persistence and ORM solutions
- **[Lombok](https://projectlombok.org/)**: To reduce boilerplate code in Java
- **Java SDK 23.x**: Language specification and runtime

## Prerequisites

To run or contribute to this project, ensure you have the following tools installed:

- Java 23.x SDK
- Maven/Gradle (Add tool as per the project's build system)
- An IDE like IntelliJ IDEA

## Setup and Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/merlint33/kata-spring-boot.git
   ```

2. Navigate to the project directory:

   ```bash
   cd your-repository
   ```

3. Build the project (use Maven/Gradle based on your setup):

   ```bash
   mvn clean install
   ```

4. Run the application:

   ```bash
   java -jar target/your-application.jar
   ```

   Alternatively, configure and deploy it on an application server (e.g., Tomcat, WildFly).

## Kata Story

This project was developed in a mean time record! As any project, some deadlines must be respected, 
and so the developers delivered ASAP.

Anyway, some decisions and practices made that project a bit messy, and **not well** tested and structured.

So here, we want you to make some improvements, or just test the code :

- We need that all tests pass green
- We want you able to see any improvements in the current code
- No modifications should be made, if no tests can prove that everything is OK

### Improve the JPA declaration entities

Take a closer look of the `ParentEntity.java` class and improve the current code of the declaration. 

After the modifications, and if you think that the improvements are OK : 
- run the `ParentServiceTest::should_save_parent_and_children` test
- make an improvement of the test if necessary

## Bonus



## Testing

To run the tests for this project, execute:

```bash
mvn test
```

Provide details about any testing or frameworks used, e.g., JUnit or TestNG.
