# 🛒 E-Commerce Application

[![Java Version](https://img.shields.io/badge/Java-17%2B-orange)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring--Boot-3.x-green)](https://spring.io/projects/spring-boot)
[![MongoDB](https://img.shields.io/badge/Database-MongoDB-47A248?logo=mongodb&logoColor=white)](https://www.mongodb.com/)

A modern, full-stack e-commerce solution built with high-performance architecture. This application provides a seamless shopping experience from product discovery to secure checkout, utilizing **Spring Boot** for a robust backend and **MongoDB** for flexible data management.

---

## 🚀 Key Features

* **Secure Authentication** – Robust user signup and login systems.
* **Dynamic Catalog** – Browse products with rich descriptions, images, and category tagging.
* **Advanced Search** – Efficiently find products via keyword search and category filtering.
* **Real-time Cart** – Manage items, update quantities, and calculate totals instantly.
* **Order Tracking** – Complete order lifecycle management from placement to status updates.
* **Persistent History** – Personalized dashboard to view and manage previous purchases.
* **Responsive UI** – Fully optimized for mobile, tablet, and desktop environments.

---

## 🛠 Tech Stack

### Backend
* **Core:** Java 17+
* **Framework:** Spring Boot (Data JPA, Web, Security)
* **Architecture:** RESTful Web Services

### Database & Storage
* **Primary Database:** MongoDB (NoSQL)
* **Image Handling:** [e.g., Cloudinary / AWS S3 / Local Storage]

### Tools & DevOps
* **Build Tool:** Maven
* **Version Control:** Git

---

## ⚙️ Setup

The app reads its database address from the `MONGODB_URI` environment variable. Without it the app stops with "The connection string is invalid". Never put the address in `application.properties`, because it contains a password.

```bash
export MONGODB_URI="mongodb+srv://<user>:<password>@<your-cluster>/"     # PowerShell: $env:MONGODB_URI = "..."
./mvnw spring-boot:run
```

---

## 📂 Project Structure

```text
ecommerce
├── backend
│   ├── src/main/java      # Source code
│   ├── src/main/resources # Configuration (application.properties)
│   └── pom.xml            # Maven dependencies
├ Readme.md

```
