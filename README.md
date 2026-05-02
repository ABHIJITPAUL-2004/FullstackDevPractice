# Course Hibernate Maven Project

Package: `com.klef.fsad.exam.course`

Database: `fsadendexam`

## Features

- Insert a new `Course` record
- View a `Course` record by id
- Hibernate automatically creates/updates the `courses` table

## Course Attributes

- `id`
- `name`
- `desc`
- `status`
- `instructor`
- `credits`
- `createdAt`

## Database Configuration

Update these values in `src/main/resources/hibernate.cfg.xml` if your MySQL credentials are different:

```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">root</property>
```

The JDBC URL uses `createDatabaseIfNotExist=true`, so MySQL can create the `fsadendexam` database automatically when the user has permission.

## Run

```bash
mvn clean compile
mvn exec:java
```
