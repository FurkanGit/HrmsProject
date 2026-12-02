# HrmsProject

A full-stack **Human Resource Management System (HRMS)** designed to streamline employee records, attendance, leave management, and organizational workflows. This monorepo contains both the Java backend API and the Angular frontend web application.

---

## 📁 Project Structure

```text
hrms-project/
├── .github/                  # GitHub workflows and templates
├── hrms-backend/             # Java backend (REST APIs, business logic, database integration)
├── hrms-frontend/            # Angular frontend (UI components, services, routing)
├── commandsJavaAngular.md    # Project setup and development command notes
└── README.md                 # Project documentation
```

---

## 🛠️ Tech Stack

* **Backend:** Java (Spring Boot / REST API)
* **Frontend:** Angular (TypeScript, HTML, CSS)
* **Version Control:** Git & GitHub

---

## 🚀 Getting Started

### Prerequisites
Make sure you have the following installed on your machine:
* **Java JDK** (17 or higher)
* **Maven** or **Gradle**
* **Node.js** & **npm**
* **Angular CLI** (`npm install -g @angular/cli`)

---

### 1️⃣ Backend Setup (`hrms-backend`)
1. Navigate to the backend directory:
   ```bash
   cd hrms-backend
   ```
2. Configure your database credentials in `src/main/resources/application.properties` (or `application.yml`).
3. Build and run the Java application:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(If using Gradle, run `./gradlew bootRun` instead.)*

---

### 2️⃣ Frontend Setup (`hrms-frontend`)
1. Open a new terminal and navigate to the frontend directory:
   ```bash
   cd hrms-frontend
   ```
2. Install the required npm packages:
   ```bash
   npm install
   ```
3. Start the Angular development server:
   ```bash
   ng serve
   ```
4. Open your browser and visit `http://localhost:4200/`.

---

## 📌 Features
* Employee Onboarding & Profile Management
* Department & Role Management
* Attendance & Leave Tracking
* Payroll / Salary Overview *(customize based on your modules)*

---

## 🤝 Contributing
1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m "Add your feature"`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request
