# ecommerce-ms-clients

## Overview

`ecommerce-ms-clients` is the customer-profile microservice in the e-commerce platform. It owns client registration and lookup, exposing a REST API so platform consumers can create client records, retrieve one by its generated code, or list all clients. A client profile stores a name, CPF, address details, email, and phone number.

The service keeps this responsibility separate from product, order, billing, and logistics workflows. It provides the client data those parts of the platform can consume without owning their business processes. The Order service (`ecommerce-ms-orders`) calls `GET /clients/{code}` to check the client of a new order and, when a payment is confirmed, to attach the client data to the order before the paid order is published.

## API

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `POST` | `/clients` | Create a client profile |
| `GET` | `/clients/{code}` | Retrieve a client by its generated code |
| `GET` | `/clients` | List client profiles |

## Architecture

### Platform architecture

The highlighted Clients service is shown in the wider platform. Dashed connections show the intended downstream invoicing and shipping workflow, not functionality implemented in the Orders repository.

```mermaid
flowchart TB
    User["User"] --> Web["Web Application"]
    User --> Mobile["Mobile Application"]
    Bank["Bank / Payment Provider"]

    subgraph Platform["Distributed Microservices Platform"]
        subgraph ProductContext["Product Bounded Context"]
            ProductAPI["Product Service"]
            ProductDB[("PostgreSQL<br/>Products")]
            ProductAPI --> ProductDB
        end
        subgraph CustomerContext["Customer Bounded Context - this service"]
            CustomerAPI["ecommerce-ms-clients<br/>Clients Service<br/>Java / Spring Boot"]
            CustomerDB[("PostgreSQL<br/>ecommerceclients")]
            CustomerAPI ==> CustomerDB
        end
        subgraph OrderContext["Order Bounded Context"]
            OrderAPI["Order Service"]
            OrderDB[("PostgreSQL<br/>Orders")]
            OrderAPI --> OrderDB
        end
        subgraph BillingContext["Billing Bounded Context"]
            BillingAPI["Billing Service"]
            BillingDB[("PostgreSQL<br/>Invoices")]
            BillingAPI --> BillingDB
        end
        subgraph LogisticsContext["Logistics Bounded Context"]
            LogisticsAPI["Logistics Service"]
            LogisticsDB[("PostgreSQL<br/>Shipments")]
            LogisticsAPI --> LogisticsDB
        end
        subgraph Kafka["Apache Kafka"]
            PaidTopic["ecommerce.payed-orders"]
            InvoicedTopic["Invoiced event"]
            ShippedTopic["Shipped event"]
        end
    end

    Web -->|REST| ProductAPI
    Web ==>|REST| CustomerAPI
    Web -->|Create order| OrderAPI
    Mobile -->|REST| ProductAPI
    Mobile ==>|REST| CustomerAPI
    Mobile -->|Create order| OrderAPI
    Bank -->|Payment status callback| OrderAPI
    OrderAPI ==>|Validate and retrieve customer| CustomerAPI
    OrderAPI -->|Validate and retrieve products| ProductAPI
    OrderAPI -->|Publish paid order| PaidTopic
    PaidTopic -.->|Intended| BillingAPI
    BillingAPI -.-> InvoicedTopic
    InvoicedTopic -.-> OrderAPI
    InvoicedTopic -.-> LogisticsAPI
    LogisticsAPI -.-> ShippedTopic
    ShippedTopic -.-> OrderAPI

    classDef service fill:#D6EAF8,stroke:#2471A3,stroke-width:2px,color:#17202A
    classDef database fill:#D5F5E3,stroke:#239B56,stroke-width:2px,color:#17202A
    classDef event fill:#FCF3CF,stroke:#D4AC0D,stroke-width:2px,color:#17202A
    classDef external fill:#FADBD8,stroke:#C0392B,stroke-width:2px,color:#17202A
    classDef highlight fill:#F5B041,stroke:#AF601A,stroke-width:4px,color:#17202A
    class ProductAPI,OrderAPI,BillingAPI,LogisticsAPI service
    class ProductDB,OrderDB,BillingDB,LogisticsDB database
    class PaidTopic,InvoicedTopic,ShippedTopic event
    class Bank external
    class CustomerAPI,CustomerDB highlight
    style CustomerContext fill:#FEF5E7,stroke:#AF601A,stroke-width:3px,color:#17202A
```

### Client workflow

```mermaid
flowchart LR
    Application["Client application"] -->|1. Create, get or list clients| Clients["Clients service"]
    Orders["Orders service"] -->|3. Get client by code| Clients
    Clients -->|2. Save or retrieve profiles| Database[("PostgreSQL<br/>ecommerceclients")]
```

### Service internals

The service follows a ports-and-adapters structure. The REST controller delegates to `ClientService`, which uses application use cases and a `ClientOutputPort`; the PostgreSQL adapter implements that port and uses MapStruct and Spring Data JPA to map and persist client records. The highlighted components below belong to `ecommerce-ms-clients`.

<!-- mermaid-checked: no \n, no em-dash/en-dash, no {} in labels, subgraphs are id["label"], arrows are -->|"label"|, all subgraphs closed by end, ids unique -->
```mermaid
flowchart TD
    subgraph Consumers["E-commerce consumers"]
        Consumer["E-commerce application"]
        OrderService["ecommerce-ms-orders<br/>Order Service"]
    end

    subgraph ClientsService["ecommerce-ms-clients"]
        ClientController["Client REST controller"]
        ClientUseCases["ClientService and use cases"]
        ClientOutputPort["ClientOutputPort"]
        PersistenceAdapter["PostgreSQL persistence adapter"]
        ClientMapper["MapStruct mapper"]
        SpringDataRepo["Spring Data JPA repository"]

        ClientController -->|"dispatches requests"| ClientUseCases
        ClientUseCases -->|"uses persistence contract"| ClientOutputPort
        PersistenceAdapter -.->|"implements port"| ClientOutputPort
        PersistenceAdapter -->|"maps client data"| ClientMapper
        PersistenceAdapter -->|"loads and saves profiles"| SpringDataRepo
    end

    ClientDatabase[("PostgreSQL client database")]
    Consumer -->|"HTTP REST"| ClientController
    OrderService -->|"Get client data by code"| ClientController
    SpringDataRepo -->|"persists client profiles"| ClientDatabase

    classDef service fill:#FCF3CF,stroke:#D4AC0D,stroke-width:2px,color:#17202A
    classDef database fill:#D5F5E3,stroke:#239B56,stroke-width:2px,color:#17202A
    classDef consumer fill:#D6EAF8,stroke:#2471A3,stroke-width:2px,color:#17202A
    class Consumer,OrderService consumer
    class ClientController,ClientUseCases,ClientOutputPort,PersistenceAdapter,ClientMapper,SpringDataRepo service
    class ClientDatabase database
```

## Technology

| Area | Technology | Role |
| --- | --- | --- |
| Runtime and API | Java 21, Spring Boot 4.0.1 | Runs the client REST service |
| Persistence | Spring Data JPA, Hibernate, PostgreSQL | Stores and retrieves client profiles |
| Mapping and API docs | MapStruct 1.6.3, Springdoc OpenAPI 3.0.0 | Maps persistence models and documents the API |