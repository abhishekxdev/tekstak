# TT Organic Farm Company - Microservices Application

This is a Spring Boot microservices application for TT Organic Farm Company that manages organic and non-organic products.

## Architecture

The application consists of the following microservices:

1. **Registry Service** (Port: 8761) - Eureka Server for service discovery
2. **Gateway Service** (Port: 8777) - API Gateway for routing requests
3. **Product Service** (Port: 9090) - Main product management service
4. **Product Greeting Service** (Port: 8091) - Greeting service
5. **Product Application** (Port: 8090) - Application service with circuit breaker

## Services Overview

### Registry Service
- **Port**: 8761
- **Purpose**: Service discovery using Netflix Eureka
- **URL**: http://localhost:8761

### Gateway Service
- **Port**: 8777
- **Purpose**: API Gateway for routing requests to appropriate microservices
- **Routes**:
  - `/api/products/add` → Product Service
  - `/api/products/updateProductQuantity/**` → Product Service
  - `/api/products/viewOrganicProduct/**` → Product Service
  - `/api/products/viewAll` → Product Service
  - `/info` → Product Application

### Product Service
- **Port**: 9090
- **Purpose**: Core product management functionality
- **Endpoints**:
  - `POST /api/products/add` - Add new product
  - `PUT /api/products/updateProductQuantity/{productId}?quantity={quantity}` - Update product quantity
  - `GET /api/products/viewOrganicProduct/{productType}` - View products by type
  - `GET /api/products/viewAll` - View all products

### Product Greeting Service
- **Port**: 8091
- **Purpose**: Provides greeting information about the company
- **Endpoint**:
  - `GET /welcome` - Returns company information

### Product Application
- **Port**: 8090
- **Purpose**: Application service with circuit breaker pattern
- **Endpoint**:
  - `GET /info` - Returns greeting information (with circuit breaker)

## Features

- **Service Discovery**: All services register with Eureka
- **API Gateway**: Centralized routing through Spring Cloud Gateway
- **Circuit Breaker**: Resilience4j circuit breaker for fault tolerance
- **Load Balancing**: Client-side load balancing
- **Exception Handling**: Global exception handling
- **Validation**: Bean validation for input data
- **Logging**: Structured logging configuration

## How to Run

1. **Start Registry Service** (Must be started first):
   ```bash
   cd Registry
   mvn spring-boot:run
   ```

2. **Start Product Service**:
   ```bash
   cd OrganicProductAppService
   mvn spring-boot:run
   ```

3. **Start Product Greeting Service**:
   ```bash
   cd OrganicProductAppGreeting
   mvn spring-boot:run
   ```

4. **Start Product Application**:
   ```bash
   cd OrganicProductAppApplication
   mvn spring-boot:run
   ```

5. **Start Gateway Service** (Start last):
   ```bash
   cd Gateway
   mvn spring-boot:run
   ```

## Testing the Application

### Through Gateway (Recommended)

1. **Add a Product**:
   ```bash
   curl -X POST http://localhost:8777/api/products/add \
   -H "Content-Type: application/json" \
   -d '{
     "productId": "AP110",
     "productName": "TestProduct",
     "quantity": 100,
     "costPerKg": 25.5,
     "productType": "Organic"
   }'
   ```

2. **View All Products**:
   ```bash
   curl http://localhost:8777/api/products/viewAll
   ```

3. **View Organic Products**:
   ```bash
   curl http://localhost:8777/api/products/viewOrganicProduct/Organic
   ```

4. **Update Product Quantity**:
   ```bash
   curl -X PUT http://localhost:8777/api/products/updateProductQuantity/AP101?quantity=200
   ```

5. **Get Company Info**:
   ```bash
   curl http://localhost:8777/info
   ```

### Direct Service Access

- **Registry Dashboard**: http://localhost:8761
- **Product Service**: http://localhost:9090/api/products/viewAll
- **Greeting Service**: http://localhost:8091/welcome
- **Product Application**: http://localhost:8090/info

## Sample Products

The application comes pre-loaded with sample products:
- AP101: OrganicManure (Organic)
- AP102: DAP (NonOrganic)
- AP103: Seaweed (Organic)
- AP104: AmoniumSulphate (NonOrganic)
- AP105: Urea (NonOrganic)
- AP106: Biovita (Organic)
- AP107: NitroPhosphate (NonOrganic)
- AP108: Maxicrop (Organic)
- AP109: DiammoniumPhosphate (NonOrganic)

## Technologies Used

- Spring Boot 3.0.6
- Spring Cloud 2022.0.2
- Netflix Eureka (Service Discovery)
- Spring Cloud Gateway
- Resilience4j (Circuit Breaker)
- OpenFeign (Service Communication)
- Bean Validation
- Logback (Logging)

## Notes

- All services must register with Eureka before the Gateway can route requests
- The circuit breaker will activate if the greeting service is unavailable
- Validation is applied to all product operations
- Global exception handling provides consistent error responses