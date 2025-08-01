# Alumni Management System - Software Requirements Specification

## 1. Scope Statement

The **Alumni Management System** aims to **enable institutions to seamlessly connect with their alumni**, while **enhancing networking opportunities** through a robust **event management and RSVP system**.

This platform will serve as a centralized hub for alumni engagement, allowing institutions to:
- Maintain updated alumni records
- Host and manage events
- Promote meaningful networking
- Foster long-term professional relationships between alumni and the institution

---

## 2. Stakeholders

- **i. Admin (Institution)** – Manages platform, verifies alumni, organizes events  
- **ii. Alumni** – Registers, updates profile, attends events, connects with peers  
- **iii. Faculty** – (Optional) Engages with alumni for academic/professional collaboration  
- **iv. Development Team** – Designs, builds, and maintains the system  

---

## 3. Problem Statement

It is a challenging task for institutions to **maintain and track their alumni network**.  
The absence of a **centralized system** makes it difficult to manage alumni details and engage them effectively. As a result, institutions **struggle to reconnect with former students** and **miss out on valuable opportunities for networking, mentorship, and collaboration**.

There is a clear need for a platform that can **store and organize alumni information**, streamline event management, and **foster long-term professional relationships** between alumni, batchmates, and the institution.

---

## 4. System Overview

A **web-based application** that enables institutions to track and manage alumni records, while providing features for **event management and RSVP tracking**.

This system will:
- Promote meaningful networking among alumni
- Strengthen alumni-institution relationships
- Enable efficient organization of events and reunions
- Serve as a long-term engagement platform
- Collect feedback
- Provide recordings of events and reunions 

---

## 5. Functional Requirements

i. Alumni registration/login
ii. Alumni record management
iii. Event hosting(admin)/registration (alumni)
iv. Feedback collection
v. Event RSVP collection
vi. Media upload
vii. Email notificaiton
---

## 6. Non-functional Requirements




---

## 7. Roles

-**Admin**
-**Alumni**

--- 

## 8. Design Constraints 

-MySQL
-50+ concurrent users
-Network speed-7Mbps
-Chromium 

---

## 9. Data Design

i.**Admin**
-id : long
-password : string

ii.**Alumni**
-id : long
-username : string
-password : string
-batch : year
-department : string
-class : string 
-profession : string
-company : string
-contact : string
-email : string

iii.**Events**
-id : long
-name : string
-date : date

iv.**Feedback**
-id : long
-Alumni_id : long
-feedback : string
-rating : int 

v.**Event_RSVP**
-id : long
-Alumni_id : long
-Event_id : long
-is_attending : boolean

---
