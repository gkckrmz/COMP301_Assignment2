
# COMP301 - gRPC Product Service

Name: Gökçe Kırmızı
Student ID: 20241604037

Requirements
- Java 21
- Maven 3.9.x

Setup & Run

Server runs on `localhost:9090`.

First, generate the protobuf/gRPC classes and compile:
```bash
mvn clean compile
```

Start the server (Terminal 1):
```bash
mvn exec:java -Dexec.mainClass="com.example.product.server.ProductServer"
```

Run the client (Terminal 2):
```bash
mvn exec:java -Dexec.mainClass="com.example.product.client.ProductClient"
```

Notes on Implementation
- `product.proto` defines `Product`, `ProductRequest`, `ProductListRequest`, `ProductListResponse` and `ProductService` (`GetProduct`, `GetAvailableProducts`, `StreamProducts`).
- `ProductRepository` holds 7 sample products in memory.
- `ProductServiceImpl` returns `NOT_FOUND` when a product ID does not exist, and streams available products in `StreamProducts`.
- `ProductClient` tests unary calls, `NOT_FOUND` handling, a 2-second deadline, and server streaming.
- Added `float rating = 7;` to `Product` for schema evolution without changing existing field numbers.

Serialization Output (Task 5.1)
For `ProductRequest` with `productId = 150`:
- Hex output: `08 96 01`
- Decoded ID: `150`

Incomplete Features
None.
