
````markdown
# Warehouse Management API

A simple RESTful API for managing a shop's warehouse inventory, built with **Java 17+** and **Spring Boot 3.x**.  

## Table of Contents
1. [Overview](#overview)
2. [Tech Stack](#tech-stack)
3. [How to Run](#how-to-run)
4. [Design Decisions](#design-decisions)
5. [Assumptions](#assumptions)
6. [API Endpoints](#api-endpoints)
7. [Sample Data](#sample-data)
8. [Notes](#notes)
9. [Postman Collection](#postman-collection)

---

## Overview

This API allows managing **Items** and their **Variants**, including:

- Tracking stock and price per variant
- CRUD operations for items and variants
- Selling variants while validating stock
- Standardized JSON responses with `status`, `message`, `data`, and `timestamp`
- Proper error handling with clear messages for:
  - Item not found
  - Variant out of stock
  - General server errors

---

## Tech Stack

- **Language:** Java 17+
- **Framework:** Spring Boot 3.x
- **Database:** H2 (in-memory, easy to run locally)
- **Version Control:** Git
- **Testing:** Postman (collection provided)
- **Build Tool:** Maven

---

## How to Run

1. Clone the repository:

```bash
git clone <YOUR_REPO_URL>
cd warehouse
````

2. Build the project:

```bash
./mvnw clean package
```

3. Run the application:

```bash
./mvnw spring-boot:run
```

4. The API will be available at:

```text
http://localhost:8080/api/items
```

5. Use Postman or cURL to test endpoints. A Postman collection is provided.

---

## Design Decisions

1. **Architecture**

   * Layered approach: Controller → Service → Repository → Model
   * DTO not strictly needed for simplicity; ApiResponse wraps all responses

2. **Response Standardization**

   * All endpoints return JSON with `status`, `message`, `data`, `timestamp`
   * Makes it easier for frontend to handle success/error cases consistently

3. **Exception Handling**

   * Custom exceptions: `ResourceNotFoundException`, `InsufficientStockException`
   * Global exception handler to standardize error responses

4. **Stock Management**

   * Selling a variant checks stock and includes remaining stock in error messages
   * Prevents negative stock

5. **Data Persistence**

   * H2 in-memory DB used for simplicity
   * Can easily switch to MySQL/PostgreSQL

---

## Assumptions

* Variant names are unique per item
* Selling variants decreases stock, but item stock is derived from variant stock
* No authentication required (for assessment simplicity)
* Stock cannot go below 0
* Single ApiResponse wrapper for all endpoints

---

## API Endpoints

| Method | Endpoint                      | Description                   | Request Body / Params                      |
| ------ | ----------------------------- | ----------------------------- | ------------------------------------------ |
| GET    | `/api/items`                  | Get all items                 | None                                       |
| POST   | `/api/items`                  | Create new item with variants | JSON Item object                           |
| GET    | `/api/items/{id}`             | Get item by ID                | PathParam: id                              |
| DELETE | `/api/items/{id}`             | Delete item by ID             | PathParam: id                              |
| POST   | `/api/items/sell/{variantId}` | Sell a variant                | PathParam: variantId, QueryParam: quantity |

**Example Response (Success)**

```json
{
    "status": 200,
    "message": "Items retrieved successfully",
    "data": [
        {
            "id": 1,
            "name": "T-Shirt",
            "variants": [
                {
                    "id": 1,
                    "name": "Red",
                    "price": 10.0,
                    "stock": 50
                }
            ]
        }
    ],
    "timestamp": "2026-03-26T07:21:31.045437716Z"
}
```

**Example Response (Insufficient Stock)**

```json
{
    "status": 400,
    "message": "Not enough stock for variant: Red. Remaining stock: 5",
    "data": null,
    "timestamp": "2026-03-26T07:31:56.621625304Z"
}
```

---

## Sample Data

```json
{
  "name": "T-Shirt",
  "variants": [
    { "name": "Red", "price": 10.0, "stock": 50 },
    { "name": "Blue", "price": 12.0, "stock": 30 }
  ]
}
```

---

## Postman Collection

Import the following JSON into Postman:

```json
{
  "info": {
    "_postman_id": "warehouse-api",
    "name": "Warehouse API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Get All Items",
      "request": {
        "method": "GET",
        "header": [],
        "url": {
          "raw": "http://localhost:8080/api/items",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["api","items"]
        }
      }
    },
    {
      "name": "Get Item By ID",
      "request": {
        "method": "GET",
        "header": [],
        "url": {
          "raw": "http://localhost:8080/api/items/1",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["api","items","1"]
        }
      }
    },
    {
      "name": "Create Item",
      "request": {
        "method": "POST",
        "header": [{"key":"Content-Type","value":"application/json"}],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"name\": \"T-Shirt\",\n  \"variants\": [\n    {\"name\":\"Red\", \"price\":10.0, \"stock\":50},\n    {\"name\":\"Blue\", \"price\":12.0, \"stock\":30}\n  ]\n}"
        },
        "url": {
          "raw": "http://localhost:8080/api/items",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["api","items"]
        }
      }
    },
    {
      "name": "Delete Item",
      "request": {
        "method": "DELETE",
        "header": [],
        "url": {
          "raw": "http://localhost:8080/api/items/1",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["api","items","1"]
        }
      }
    },
    {
      "name": "Sell Variant",
      "request": {
        "method": "POST",
        "header": [],
        "url": {
          "raw": "http://localhost:8080/api/items/sell/1?quantity=2",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["api","items","sell","1"],
          "query": [{"key":"quantity","value":"2"}]
        }
      }
    }
  ]
}
```
