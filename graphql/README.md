# GraphQL Server with Spring Boot (Java)

## Description of the Chosen Technology
This project implements a GraphQL server using **Spring Boot** and **Spring for GraphQL** in Java. Spring Boot is a popular Java framework for building production-ready applications, and Spring for GraphQL provides seamless integration for GraphQL APIs, including support for queries, mutations, and subscriptions. The project uses JPA (Java Persistence API) for database access and Reactor for reactive streams (subscriptions).

## Explanation of the Schema
- **Queries**
  - `books`: Returns a list of books. If the `author` field is requested, it fetches books with their authors using an optimized query.
  - `bookById(id: Integer)`: Returns a single book by its ID, including its author.
- **Mutations**
  - `addBook(name: String, pageCount: Integer, authorId: Integer)`: Adds a new book with the specified author.
  - `addAuthor(name: String)`: Adds a new author.
- **Subscriptions**
  - `bookAdded`: Real-time subscription that emits new books as they are added.
- **Schema Mapping**
  - `author(Book)`: Resolves the author for a given book (used for nested queries).

## Setup Instructions
1. Clone the repository.
2. Ensure you have Java 21+ and Maven installed (or use `mvnw`).
3. Configure your database in `src/main/resources/application.yml`.
4. Run the server:
   ```
   ./mvnw spring-boot:run
   ```
5. Access GraphiQL at `http://localhost:8080/graphiql?path=/graphql` or use Postman for queries, mutations, and subscriptions.

## Notes
- Subscriptions require a WebSocket client (Apollo Sandbox, Postman, etc.) and the server must support the `graphql-ws` protocol.
- The project uses `@EntityGraph` and optimized JPA queries to fetch related data only when requested.
- Lombok is used for reducing boilerplate in model classes.
