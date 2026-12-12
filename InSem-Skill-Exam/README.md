# Supplier Order Management - Spring Boot Application
## KLEF FSAD Exam | Package: com.klef.fsad.exam | DB: fsadexam

---

## Project Structure

```
com.klef.fsad.exam
├── SupplierOrderApplication.java       ← Main class
├── model/
│   └── SupplierOrder.java              ← Entity class
├── repository/
│   └── SupplierOrderRepository.java    ← JPA Repository
├── service/
│   ├── SupplierOrderService.java       ← Service Interface
│   └── SupplierOrderServiceImpl.java   ← Service Implementation
└── controller/
    └── SupplierOrderController.java    ← REST Controller
```

---

## SupplierOrder Entity Fields

| Field            | Type       | Constraints          |
|------------------|------------|----------------------|
| supplierOrderId  | Long       | Manual, NOT NULL, PK |
| name             | String     | NOT NULL             |
| orderDate        | LocalDate  | NOT NULL             |
| status           | String     | NOT NULL             |
| supplierName     | String     | NOT NULL             |
| quantity         | Integer    | NOT NULL             |
| totalAmount      | Double     | NOT NULL             |
| deliveryAddress  | String     | Optional             |
| remarks          | String     | Optional             |

---

## application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fsadexam?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
server.port=8080
```

---

## API Endpoints

| Method | URL                             | Description              |
|--------|---------------------------------|--------------------------|
| POST   | /supplierorder/add              | Add a new Supplier Order |
| GET    | /supplierorder/viewall          | Get all Supplier Orders  |
| GET    | /supplierorder/view/{id}        | Get Order by ID          |

---

## Postman Testing

### 1. POST - Add Supplier Order
- **Method:** POST
- **URL:** `http://localhost:8080/supplierorder/add`
- **Headers:** `Content-Type: application/json`
- **Body (raw JSON):**
```json
{
    "supplierOrderId": 101,
    "name": "Office Supplies Order",
    "orderDate": "2024-01-15",
    "status": "PENDING",
    "supplierName": "ABC Traders",
    "quantity": 50,
    "totalAmount": 15000.00,
    "deliveryAddress": "KLEF University, Vaddeswaram, AP",
    "remarks": "Urgent delivery required"
}
```
- **Expected Response (201 Created):**
```
Supplier Order Added Successfully with ID: 101
```

### 2. GET - View All Supplier Orders
- **Method:** GET
- **URL:** `http://localhost:8080/supplierorder/viewall`
- **Expected Response (200 OK):**
```json
[
    {
        "supplierOrderId": 101,
        "name": "Office Supplies Order",
        "orderDate": "2024-01-15",
        "status": "PENDING",
        "supplierName": "ABC Traders",
        "quantity": 50,
        "totalAmount": 15000.0,
        "deliveryAddress": "KLEF University, Vaddeswaram, AP",
        "remarks": "Urgent delivery required"
    }
]
```

### 3. GET - View Supplier Order by ID
- **Method:** GET
- **URL:** `http://localhost:8080/supplierorder/view/101`
- **Expected Response (200 OK):**
```json
{
    "supplierOrderId": 101,
    "name": "Office Supplies Order",
    "orderDate": "2024-01-15",
    "status": "PENDING",
    "supplierName": "ABC Traders",
    "quantity": 50,
    "totalAmount": 15000.0,
    "deliveryAddress": "KLEF University, Vaddeswaram, AP",
    "remarks": "Urgent delivery required"
}
```

---

## Error Cases

### NULL Supplier Order ID (400 Bad Request)
```json
{ "supplierOrderId": null, "name": "Test", ... }
```
Response: `Error: Supplier Order ID must not be null!`

### Duplicate ID (returns message)
```json
{ "supplierOrderId": 101, ... }  // already exists
```
Response: `Supplier Order with ID 101 already exists.`
