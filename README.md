# College Management System API

This project is a Spring Boot application built to demonstrate advanced Spring Data JPA mappings and entity relationship management.

## 🚀 Tech Stack
* **Java & Spring Boot**
* **Spring Data JPA / Hibernate**
* **MySQL Database**
* **REST APIs** (Spring Web)

## 🧠 Key JPA Concepts Implemented
* **One-to-One (@OneToOne):** Linked \`Student\` to their \`AdmissionRecord\` with cascading operations.
* **One-to-Many / Many-to-One (@OneToMany, @ManyToOne):** Established the bidirectional relationship between a \`Professor\` and their \`Subjects\`.
* **Many-to-Many (@ManyToMany):** Configured complex Join Tables to allow a \`Student\` to enroll in multiple \`Subjects\` and be taught by multiple \`Professors\`.
* **Bidirectional Mapping:** Utilized \`mappedBy\` and \`@JoinColumn\` to properly assign relationship owners.
* **JSON Serialization:** Implemented \`@JsonIgnore\` to prevent infinite recursion during REST API calls.
