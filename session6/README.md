# GraphQL Server with Apollo Server (Node.js)

## Description of the Chosen Technology
This project implements a GraphQL server using **Apollo Server** and **Express** in Node.js. Apollo Server is a popular framework for building GraphQL APIs in JavaScript/TypeScript, and Express is a flexible web server for Node.js. The project uses Mongoose for MongoDB integration and supports queries, mutations, and subscriptions.

## Explanation of the Schema
- **Queries**
  - `drivers`, `packages`, `routes`, `trucks`, `warehouses`: Return lists of each entity.
  - `driverById(id: ID)`, etc.: Return a single entity by its ID.
- **Mutations**
  - Add, update, or delete entities (drivers, packages, routes, trucks, warehouses).
- **Schema Mapping**
  - Resolvers map GraphQL types and fields to JavaScript functions for data fetching and manipulation.

## Setup Instructions
1. Clone the repository.
2. Ensure you have Node.js 18+ and npm installed.
3. Configure your MongoDB connection in `src/db.js` or via environment variables.
4. Install dependencies:
   ```
   npm install
   ```
5. Run the server:
   ```
   npm start
   ```
6. Access GraphQL Playground at `http://localhost:4000/` or use Postman/Apollo Sandbox for queries, mutations, and subscriptions.

## Notes
- Subscriptions require a WebSocket client and the server must support the `graphql-ws` protocol.
- The project uses Mongoose for ODM and resolver functions for each type and field.
- Nodemon can be used for hot reload during development.
