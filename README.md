# 🎓 Course Registration System

A full-stack web application that allows students to register for courses and view available courses. Built using Spring Boot, MySQL, and a simple HTML/CSS frontend.

---

## 🚀 Features

- 📚 View available courses (Java, Python, C++)
- 📝 Register students for courses
- 👨‍🎓 Store student details in MySQL database
- 🔗 REST APIs using Spring Boot
- 🎨 Clean and responsive UI
- ⚡ Real-time interaction between frontend and backend

---

## 🛠️ Tech Stack

- **Backend:** Spring Boot (Java)
- **Database:** MySQL
- **Frontend:** HTML, CSS, JavaScript
- **Tools:** IntelliJ IDEA, Postman, GitHub

---

## 📂 Project Structure
src/
├── main/
│ ├── java/com/example/Course/Registration/
│ │ ├── controller/
│ │ ├── model/
│ │ ├── repository/
│ │ └── CourseRegistrationApplication.java
│ └── resources/
│ ├── static/ (Frontend)
│ └── application.properties


---

## ⚙️ Setup & Run

### 1️⃣ Clone the repository

git clone https://github.com/bharath5229/course-registration-system.git


### 2️⃣ Open in IntelliJ

### 3️⃣ Configure MySQL

- Create database:

CREATE DATABASE course_db;


- Update `application.properties`:

spring.datasource.username=root
spring.datasource.password=your_password


### 4️⃣ Run the application

Run:

CourseRegistrationApplication.java


### 5️⃣ Open in browser


http://localhost:8081


---

## 🔗 API Endpoints

| Method | Endpoint | Description |
|--------|---------|------------|
| GET | /api/courses | Get all courses |
| POST | /api/courses | Add new course |
| POST | /api/register | Register student |
| GET | /api/courses/{id}/students | Get students by course |

---

## ✨ Future Improvements

- 🔽 Dropdown for course selection
- 📊 Show student count per course
- 🎨 Improved UI (cards, animations)
- 🔐 User authentication (login system)

---

## 👨‍💻 Author

**Bharath S**

---

## ⭐ If you like this project

Give it a star ⭐ on GitHub!