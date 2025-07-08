# Project Name: Copilot Sandbox API: Digital Content Management

This is a sandbox Spring Boot REST API application designed to test and explore the capabilities of GitHub Copilot in IntelliJ IDEA. It simulates a simplified digital content management system.

## Core Functionality:

- Content Management: Allows for the creation, retrieval, updating, and deletion of two primary entities: Article and Author.

- Data Structures: Employs complex data structures within its schemas, including lists (e.g., tags, comments, socialMediaLinks, expertiseAreas) and date/time fields (e.g., publishedDate, lastUpdatedDate, dateOfBirth, joinedDate, commentDate).

- Persistence: Integrates with MongoDB for data storage, with MongoDB running in a Docker container for easy setup and isolation.

- API Design: Follows RESTful principles, exposing dedicated endpoints for each entity and supporting standard CRUD operations, along with some advanced queries (e.g., searching authors by name, filtering articles by publish date range).

## Key Technologies:

- Backend: Java, Spring Boot

- Database: MongoDB

- Containerization: Docker

## Entities and Their Relationships:

- Author: Represents a content creator. An Author can have multiple social media links and areas of expertise.

- Article: Represents a piece of digital content. Each Article is associated with a single Author and can have multiple tags and comments.

## General Instructions for Copilot

- Context Awareness: Always consider the overall application context, including existing classes, dependencies, and architectural patterns (e.g., Controller, Service, Repository layers).

- Spring Boot Conventions: Adhere to standard Spring Boot conventions for annotations (@RestController, @Service, @Repository, @Document, @Autowired, etc.), configuration, and project structure.

- MongoDB Integration: Utilize Spring Data MongoDB for all database interactions. Prefer MongoRepository interfaces for basic CRUD operations and consider MongoTemplate for more complex queries if necessary.

- RESTful Principles: Ensure generated endpoints follow RESTful design principles (e.g., proper HTTP methods, status codes, resource-based URLs).

- Error Handling: Include basic error handling mechanisms (e.g., @ExceptionHandler for controllers, custom exceptions where appropriate).

- Data Validation: Suggest basic input validation where applicable (e.g., using @Valid and JSR 303 annotations).

- Lombok: Assume Lombok is used for boilerplate code (getters, setters, constructors, builders).

- Java Best Practices: Write clean, readable, and idiomatic Java code. Use meaningful variable and method names.

- Comments: do not add extensive comments if the code is self-explanatory. If any function is too complex, provide a brief comment explaining its purpose.

- Imports: Ensure all necessary imports are present and correctly organized. Use explicit imports, avoid using wildcard imports.

## Specific Data Structure Handling

- Dates: Use java.time.Instant for date fields in MongoDB documents, ensuring proper serialization/deserialization.

- Lists: For fields that are lists of primitives (e.g., tags, expertiseAreas), use List<String>. For lists of complex objects (e.g., socialMediaLinks, comments), define appropriate nested classes.

- Object IDs: For MongoDB document IDs, use org.springframework.data.annotation.Id and String type in Java, allowing Spring Data MongoDB to handle the ObjectId conversion.

- Relationships: Model relationships (e.g., authorId in Article) using the String representation of the ObjectId from the related document. Avoid complex embedded documents unless explicitly requested.