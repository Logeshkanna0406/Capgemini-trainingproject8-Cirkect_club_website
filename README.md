# 🏏 Cricket Match Ticket Booking System

A **Java Servlet + JDBC + MySQL** based web application developed to manage cricket matches and ticket booking. The application provides separate modules for **Admin**, **Player**, and **Audience**, allowing efficient match management and online ticket reservation.

---

# 🚀 Features

## 👨‍💼 Admin Module

- Secure Admin Login
- Add New Match
- Update Match Details
- Delete Match
- View All Matches
- View Booked Tickets
- View Match Reports
- Logout

---

## 🏏 Player Module

- View Upcoming Match Schedule
- View Match Date
- View Match Venue

---

## 🎟 Audience Module

- View Available Matches
- View Remaining Tickets
- Book Match Tickets
- Ticket Booking Confirmation
- Validation Messages

---

# 🛠 Technologies Used

- Java
- Jakarta Servlet
- JDBC
- MySQL
- HTML5
- CSS3
- Apache Tomcat 11
- Eclipse IDE

---

# 🗃 Database

## Database

```text
servelet
```

### Table : `matchinfo`

| Column |
|---------|
| id |
| title |
| mdate |
| venue |
| totaltickets |

### Table : `ticketinfo`

| Column |
|---------|
| id |
| customername |
| mobile |
| tickets |
| matchid |

---

# 📂 Project Structure

```text
Cricket Match Ticket Booking System
│
├── src
│   ├── com.contoller
│   │     ├── AdminLoginServlet.java
│   │     ├── AdminHomeServlet.java
│   │     ├── AddContoller.java
│   │     ├── edit.java
│   │     ├── editcontroller.java
│   │     ├── updatematch.java
│   │     ├── deletecontroller.java
│   │     ├── PlayerMatchesServlet.java
│   │     ├── ViewMatchesServlet.java
│   │     ├── BookTicketServlet.java
│   │     ├── BookTicketConfirmServlet.java
│   │     ├── BookedTicketsServlet.java
│   │     ├── ReportServlet.java
│   │     └── LogoutServlet.java
│   │
│   └── com.model
│         ├── DBConn.java
│         ├── Match.java
│         ├── MatchDao.java
│         ├── Ticket.java
│         └── TicketDao.java
│
├── webapp
│     ├── first.html
│     ├── adminlogin.html
│     ├── adminhome.html
│     ├── playerhome.html
│     ├── audiencehome.html
│     └── addform.html
│
└── MySQL Database
      ├── matchinfo
      └── ticketinfo
```

---

# 🎯 Functionalities

## Admin

- Login
- Add Match
- Update Match
- Delete Match
- View Matches
- View Booked Tickets
- View Reports
- Logout

## Player

- View Match Schedule

## Audience

- View Available Matches
- Book Tickets
- View Remaining Tickets

---

# ✅ Validations

## Match Validation

- Match title cannot be empty.
- Venue must be selected.
- Match date cannot be a past date.
- Total tickets must be greater than 0.

## Ticket Booking Validation

- Customer name cannot be empty.
- Mobile number cannot be empty.
- Mobile number must contain exactly 10 digits.
- Cannot book more tickets than available.
- Displays success message after successful booking.

---

# 📊 Reports

The Admin Report page displays:

- Match Name
- Venue
- Total Tickets
- Booked Tickets
- Remaining Tickets

---

# 🔄 Application Flow

```text
Home Page
      │
      ├────────────┬──────────────┐
      │            │              │
      ▼            ▼              ▼
  Admin         Player        Audience
  Login           │              │
      │           │              │
      ▼           ▼              ▼
 Dashboard   View Matches   View Matches
      │                          │
      ├── Add Match              │
      ├── Manage Matches         ▼
      ├── Reports           Book Tickets
      ├── Booked Tickets         │
      └── Logout                 ▼
                          Booking Successful
```

---

# 💡 Highlights

- MVC Architecture
- JDBC Database Connectivity
- CRUD Operations
- Session Management
- Foreign Key Relationships
- Dynamic HTML Generation using Servlets
- Ticket Availability Tracking
- Input Validation
- Responsive User Interface

---

# 📸 Screenshots

Include screenshots of:

- Home Page
- Admin Login
- Admin Dashboard
- Add Match
- Manage Matches
- Update Match
- Player Match Schedule
- Audience Match List
- Ticket Booking
- Booked Tickets
- Reports

---

# 🔮 Future Enhancements

- User Registration & Login
- Online Payment Integration
- QR Code Ticket Generation
- Email Confirmation
- Seat Selection
- Search Matches
- Match Cancellation Notification
- Export Reports to PDF/Excel

---

# 👨‍💻 Developed By

**Logeshkanna**

B.E. Computer Science and Engineering

---

## ⭐ Support

If you like this project, please consider giving it a ⭐ on GitHub!
