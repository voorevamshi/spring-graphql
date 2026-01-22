
````md
# 📘 GraphQL Basics – Beginner Guide

This guide introduces the **top 10 fundamental GraphQL concepts** for beginners. It is designed as a quick reference to understand how GraphQL works, with simple explanations and examples.

---

## 1️⃣ GraphQL Schema

The **schema** is the blueprint of a GraphQL API. It defines what data can be queried or modified.

```graphql
type Query {
  user(id: ID!): User
}

type User {
  id: ID!
  name: String
  email: String
}
````

✅ Think of it as a **contract** between client and server.

***

## 2️⃣ Types

Types define the **structure of data**.

### Common Scalar Types

*   `String`
*   `Int`
*   `Float`
*   `Boolean`
*   `ID`

```graphql
type User {
  id: ID!
  name: String
  age: Int
}
```

***

## 3️⃣ Query (Read Data)

Queries are used to **fetch data**.

```graphql
query {
  user(id: 1) {
    name
    email
  }
}
```

✅ Clients ask exactly for the fields they need.

***

## 4️⃣ Mutation (Write Data)

Mutations are used to **create, update, or delete data**.

```graphql
mutation {
  createUser(name: "Vamshi", email: "v@abc.com") {
    id
    name
  }
}
```

✅ Equivalent to POST/PUT/DELETE in REST.

***

## 5️⃣ Arguments

Arguments allow passing parameters to queries or mutations.

```graphql
query {
  user(id: 5) {
    name
  }
}
```

✅ Similar to method parameters in backend APIs.

***

## 6️⃣ Resolvers

Resolvers are **server-side functions** that decide how data is fetched.

```java
@QueryMapping
public User user(@Argument Long id) {
  return userService.findById(id);
}
```

✅ Schema defines **what**, resolver defines **how**.

***

## 7️⃣ Input Types

Used to pass structured objects to mutations.

```graphql
input CreateUserInput {
  name: String!
  email: String!
}
```

```graphql
mutation {
  createUser(input: { name: "Vamshi", email: "v@abc.com" }) {
    id
  }
}
```

✅ Cleaner and more scalable than long argument lists.

***

## 8️⃣ Non-Null (!) and Lists (\[])

```graphql
name: String!        # must not be null
users: [User]        # list of users
users: [User!]!      # non-null list with non-null items
```

✅ Helps enforce data consistency.

***

## 9️⃣ Fragments

Fragments allow **reusing field selections**.

```graphql
fragment UserFields on User {
  id
  name
  email
}

query {
  user(id: 1) {
    ...UserFields
  }
}
```

✅ Improves readability and avoids duplication.

***

## 🔟 Subscriptions (Real-Time Data)

Subscriptions provide **real-time updates** using WebSockets.

```graphql
subscription {
  userCreated {
    id
    name
  }
}
```

✅ Useful for notifications, chats, and live dashboards.

***

## 🧠 Summary Table

| Concept          | Purpose             |
| ---------------- | ------------------- |
| Schema           | API contract        |
| Types            | Data structure      |
| Query            | Read data           |
| Mutation         | Write data          |
| Arguments        | Pass parameters     |
| Resolvers        | Data fetching logic |
| Input Types      | Structured inputs   |
| Non-Null & Lists | Data guarantees     |
| Fragments        | Reuse fields        |
| Subscriptions    | Real-time updates   |

***

## ✅ Beginner Tip

> If you understand **Schema, Query, Mutation, and Resolver**, you already understand the core of GraphQL.


## ✅ Want me to help further?
I can:
- ✅ Add **Spring Boot GraphQL examples**
- ✅ Add **Postman request samples**
- ✅ Add **GraphQL vs REST section**
- ✅ Convert this into **interview prep notes**
- ✅ Add **diagrams (ASCII / Mermaid)**

Just tell me 👍
```
