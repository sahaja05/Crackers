# crackers_site

web site to sell and buy crackers

# Getting Started

To Establish Windows Auth in IntelliJ IDEA:

```
CTRL + ALT + SHIFT +  S
```

Under **Platform Settings** select **SDKs** then select the SDK you are using to run the application.
In **Classpath** menu, click the **"** **+** **"** icon and select path 

```
{Project Root}
├── Api
│   └── jkcracker
│       └── lib
│           └── sqljdbc_12.8
│               └── enu
│                   └── auth
│                       └── x64
│                           └── mssql-jdbc_auth-12.8.1.x64.dll
```


#
28th August 2024: API Architecture defined, API Structure defined for user_info_write

30th August 2024: API Flow for User Info

3rd september 2024:

## Features

- CRUD operations for managing UserInfo.
- Integrated Swagger for API documentation and easy testing.
- JSON helper class for serialization and deserialization of JSON data.

## Project Structure

- _Model_: Created ApiPayload model class to represent standard structure for request and response.
- _Entity_: created UserInfo table.
- _Repository_: UserInfoRepository interface for database operations.
- _Service_: UserInfoService class implementing business logic for CRUD operations.
- _Controller_: UserInfoController class with REST endpoints for writing, reading lists, and reading user information.
- _Helper_: JsonHelper class for handling JSON serialization and deserialization.
- _Configuration_: Swagger UI integrated for API documentation.

-wrote comments for all classes.
-wrote swagger documentation for UserController.
-changed read method.

4th september 2024:
-created ProductInfo entity with required fields and corresponding repository, service, controller layers.
-Implemented read method for retrieving product list.

5th september 2024:
-wrote methods for write operations and reading filtered products operation based on title and added routes for those methods in controller.

https://learn.microsoft.com/en-us/training/modules/deploy-java-spring-boot-app-service-mysql/
