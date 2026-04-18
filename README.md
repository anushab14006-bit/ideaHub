# IdeaHub 🚀

IdeaHub is a full-stack web application designed for developers and creators to collaborate, share project ideas, and assemble teams. 

## 🌟 Key Features

*   **Premium Glassmorphism UI**: A beautiful, responsive interface featuring interactive cards, glowing neon accents, and smooth micro-animations.
*   **JWT Authentication**: Secure user registration and login endpoints utilizing Spring Security and JSON Web Tokens.
*   **Intelligent Search & Filtering**: Built-in search engine to filter project ideas instantly.
*   **Algorithmic "Skill Match %"**: Dynamically grades your declared technical skills against the required skills of every project and generates a color-coded percentage badge so you know exactly which projects fit you.
*   **Live Discussions**: Built-in commenting system for every idea card.
*   **Collaboration Engine**: Seamless "Join Project" matching logic that lets project owners accept or reject pending requests.

## 🛠️ Tech Stack

*   **Backend**: Java, Spring Boot, Spring Security, Spring Data JPA, Hibernate
*   **Frontend**: HTML5, Vanilla CSS3 (Custom Design System), JavaScript (Fetch API)
*   **Database**: MySQL
*   **Authentication**: JWT (JSON Web Tokens)

## ⚙️ How to Run Locally

### Prerequisites
*   Java Development Kit (JDK) 17+
*   MySQL Server (Configured with database `ideahub_db`)

### Instructions
1. Clone this repository to your local machine.
2. Ensure your MySQL server is running and update `src/main/resources/application.properties` with your MySQL connection credentials if necessary.
3. Open a terminal in the project root and start the application:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Open your browser and navigate to `http://localhost:8080`.

## 📸 Demonstration
IdeaHub offers a real-world tech stack with robust database relationships (One-To-Many, Many-To-One) showcasing clean RESTful APIs and dynamic DOM updates.

Enjoy collaborating!
