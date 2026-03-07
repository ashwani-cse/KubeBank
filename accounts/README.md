# Accounts Microservice

This service is responsible for managing all account-related operations within the Kubebank platform.

It is designed as part of a microservices-based banking architecture where each service handles a specific domain. This service manages account information and will interact with other services such as customer, transactions, and payments.

## Features
- Create and manage bank accounts
- Retrieve account details
- Update account information
- Delete accounts
- Handle account-related business logic
- Integrate with other services for a seamless banking experience
- Ensure data consistency and security across all account operations


## Database Configuration
### H2 Database
The service uses an H2 in-memory database for development and testing purposes. 
The configuration can be found in the `application.yaml` file:
- For DDL generation during application startup, the default file is `schema.sql` located in the `resources` directory.
- If you want to use a custom file-name like `accounts-schema.sql.yaml`, you need to  specify it in the `application.yaml`:
```yaml
spring:
  sql:
   init:
    schema-locations: classpath:accounts-schema.sql
```
#### Run h2-console in browser
To access the H2 database console, you can run the application and navigate to `http://localhost:8080/h2-console` in your web browser. Use the following credentials to log in:
- **JDBC URL**: `jdbc:h2:mem:accountsdb`
- **Username**: `sa`
- **Password**: (leave blank)

### Open API Documentation
The service provides OpenAPI documentation for its RESTful APIs. You can access the API documentation at `http://localhost:8080/swagger-ui/index.html` after running the application. 
- Go to https://springdoc.org/ and copy-paste open-api dependencies to your pom.xml file
- As of now only springboot 3.x.x is supported by springdoc-openapi.

### PostgreSQL Database
For production environments, it is recommended to use a PostgreSQL database.