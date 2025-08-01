# Alumni Management System - Software Design Document (SDD)

## 1. Introduction

The Alumni Management System is a web-based platform designed to streamline and strengthen the connection between educational institutions and their alumni. It offers features such as event management, RSVP tracking, media sharing, and feedback collection to promote ongoing engagement and professional networking.

---

## 2. System Overview

The Alumni Management System is a **web-based application** designed to:

* Connect **institutions** with their **alumni**
* Provide a **platform for event management**
* Allow **RSVPs, feedback**, and **media uploads**
* Promote ongoing **networking and collaboration**

The system is **modular**, scalable, and cloud-deployable. It consists of:

* A **frontend SPA** (Single Page Application)
* A **RESTful backend API**
* A **relational database**
* An **Email service** integration

---

## 3. System Architecture



* **Client**: Web browser (Chrome/Edge)
* **Frontend**: ReactJS (SPA), Material UI
* **Backend**: Node.js with Express.js
* **Database**: MySQL (Relational)
* **Email**: Nodemailer with SMTP
* **Media Storage**: Cloud file storage (AWS S3 or similar)

---

## 4. Technology Stack

| Layer         | Technology                | Purpose                       |
| ------------- | ------------------------- | ----------------------------- |
| Frontend      | ReactJS, HTML5, CSS3      | User interface                |
| Backend       | Node.js, Express.js       | API handling & business logic |
| Database      | MySQL                     | Persistent data storage       |
| Storage       | AWS S3 / Firebase Storage | Event media (images/videos)   |
| Notifications | Nodemailer                | Email invites/confirmations   |
| Hosting       | Render / Vercel / Railway | Web hosting & deployment      |
| Dev Tools     | Git, GitHub               | Version control               |

---

## 5. Modules and Components

### 5.1 User Authentication

* JWT-based login
* Role-based access: Admin / Alumni

### 5.2 Alumni Management

* Profile creation & updates
* Batch/year/department filtering

### 5.3 Event Management

* Admin: Create, edit, delete events
* Alumni: View, RSVP to events

### 5.4 RSVP & Attendance

* Record RSVP status
* Display attendee list for admins

### 5.5 Feedback Module

* Alumni submit feedback + rating
* Admin views feedback per event

### 5.6 Email Notifications

* Registration confirmation
* Event invite/reminder mails

### 5.7 Media Upload & Display

* Upload event images/videos
* Display gallery per event

---

## 6. Database Design

### Tables & Schema

| **Table**    | **Fields**                                                                                            |
| ------------ | ----------------------------------------------------------------------------------------------------- |
| `Admin`      | `id (PK)` `password`                                                                                  |
| `Alumni`     | `id (PK)` `username` `password` `batch` `department` `class` `profession` `company` `contact` `email` |
| `Events`     | `id (PK)` `name` `date`                                                                               |
| `Feedback`   | `id (PK)` `alumni_id (FK)` `feedback` `rating`                                                        |
| `Event_RSVP` | `id (PK)` `alumni_id (FK)` `event_id (FK)` `is_attending`                                             |

### Relationships

* `Alumni` ↔ `Feedback`: One-to-many
* `Alumni` ↔ `Event_RSVP`: Many-to-many (via bridge table)
* `Events` ↔ `Event_RSVP`: Many-to-many

---

## 7. UI Design Overview

### Admin Dashboard

* Event creation form
* RSVP tracking
* Feedback viewing
* Alumni search/filter

### Alumni Dashboard

* Profile page
* Event list with RSVP buttons
* Feedback form
* Event media gallery

---

## 8. Security Considerations

* Passwords hashed with bcrypt
* JWT for session management
* HTTPS for secure data transmission
* Input validation & sanitization
* Role-based access control

---

## 9. Performance & Constraints

| Constraint           | Design Choice                            |
| -------------------- | ---------------------------------------- |
| 7 Mbps Network       | Optimize image/media sizes, lazy loading |
| 50+ Concurrent Users | Connection pooling, query indexing       |
| Browser: Chromium    | React compatibility ensured              |

---

## 10. Future Enhancements

* Chat between alumni
* Mobile app (React Native)
* Admin analytics dashboard
* Job board for alumni
* Social login (Google/Facebook)

---

## 11. Deployment Plan

* **Dev**: Local dev with Docker & `.env` configs
* **Test**: CI pipeline with Jest & Postman tests
* **Prod**: Deployment on Render/Vercel with MySQL on PlanetScale

---

## 12. Appendix

* Wireframes (to be added)
* ER Diagram (optional)
* REST API Specification (can be added next)
