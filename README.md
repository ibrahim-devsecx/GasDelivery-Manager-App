# Gas Delivery Manager

**Gas Delivery Manager** is an Android application that allows gas delivery distributors or employees to receive customer gas requests, view customer locations on Google Maps, manage order status, contact customers, and send notifications.

This repository represents the **Manager / Employee side** of the Gas Delivery system.

The project was built as part of a graduation project to simplify the gas delivery process, improve communication between customers and distributors, and organize delivery requests using Firebase, Google Maps, and push notifications.

---

## Features

- Splash screen
- Employee login
- Phone number verification
- View customer requests on Google Maps
- Display customer locations using gas markers
- View selected customer request details
- Show customer name, phone number, gender, date, and time
- Contact customers directly through WhatsApp
- Update order status
- View all submitted customer requests
- Send custom notifications to users
- Receive new request notifications
- Arabic user interface
- Google Maps integration

---

## Screenshots

<table align="center">
  <tr>
    <td align="center">
      <img src="screenshots/splash_manager.jpg" alt="Splash Screen" width="220"/>
    </td>
    <td align="center">
      <img src="screenshots/login_manager.jpg" alt="Login Screen" width="220"/>
    </td>
    <td align="center">
      <img src="screenshots/map_requests.jpg" alt="Requests Map Screen" width="220"/>
    </td>
  </tr>
  <tr>
    <td align="center"><b>Splash Screen</b></td>
    <td align="center"><b>Login Screen</b></td>
    <td align="center"><b>Requests Map</b></td>
  </tr>

  <tr>
    <td align="center">
      <img src="screenshots/request_details.jpg" alt="Request Details Screen" width="220"/>
    </td>
    <td align="center">
      <img src="screenshots/all_requests.jpg" alt="All Requests Screen" width="220"/>
    </td>
    <td align="center">
      <img src="screenshots/send_notification.jpg" alt="Send Notification Screen" width="220"/>
    </td>
  </tr>
  <tr>
    <td align="center"><b>Request Details</b></td>
    <td align="center"><b>All Requests</b></td>
    <td align="center"><b>Send Notification</b></td>
  </tr>

  <tr>
    <td align="center">
      <img src="screenshots/notification.jpg" alt="Notification Screen" width="220"/>
    </td>
  </tr>
  <tr>
    <td align="center"><b>Notification</b></td>
  </tr>
</table>

---

## Tech Stack

- Android
- Java
- XML Views
- Firebase Authentication
- Firebase Realtime Database
- Firebase Cloud Messaging
- Google Maps Platform APIs
- Google Maps SDK
- Retrofit
- Android Studio
- WhatsApp Intent

---

## App Flow

```text
Splash Screen
      ↓
Employee Login
      ↓
Phone Verification
      ↓
Requests Map
      ↓
Select Customer Request
      ↓
Request Details
      ↓
Update Order Status / Contact Customer
      ↓
All Requests / Send Notification
```

---

## How It Works

1. The employee opens the application.
2. The splash screen appears for a few seconds.
3. The employee logs in using a phone number.
4. The employee verifies the phone number using a verification code.
5. The app displays Google Maps.
6. Customer gas requests appear on the map as gas markers.
7. The employee selects a customer request from the map.
8. The app displays full customer request details.
9. The employee can contact the customer through WhatsApp.
10. The employee can update the request status.
11. The employee can view all submitted customer requests.
12. The employee can send notifications to users.
13. Users receive notifications through Firebase Cloud Messaging.

---

## Main Components

### Authentication

Responsible for:

- Logging in employees
- Verifying employee phone number
- Managing employee session

### Requests Map

Responsible for:

- Displaying Google Maps
- Showing customer request locations
- Displaying gas markers on the map
- Allowing the employee to select a customer request
- Opening the selected request details

### Request Details

Responsible for:

- Displaying selected customer information
- Showing customer phone number and gender
- Showing request date and time
- Showing customer location on the map
- Allowing the employee to contact the customer
- Allowing the employee to update request status

### All Requests

Responsible for:

- Displaying all customer requests
- Showing request date and time
- Showing customer phone number
- Organizing requests in a list or grid format

### Notifications

Responsible for:

- Sending custom notifications to users
- Receiving Firebase Cloud Messaging notifications
- Showing notification updates to users
- Sending notification requests using Retrofit

---

## Firebase Structure

The application uses Firebase as the backend service.

Main Firebase services used:

```text
Firebase Authentication
Firebase Realtime Database
Firebase Cloud Messaging
```

Firebase is used to store:

- Employee accounts
- Customer information
- Delivery requests
- Request status
- Location data
- Notification data

---

## Google Maps Usage

Google Maps is used to:

- Display customer locations
- Show gas request markers
- Help distributors find customer locations
- Display the selected customer location inside the request details screen

---

## Retrofit Usage

Retrofit is used to send notification requests to Firebase Cloud Messaging.

The app prepares the notification title and message, then sends the request to notify users about offers, updates, or order-related messages.

---

## Project Goals

This project was developed to:

- Make gas delivery management easier for distributors
- Help employees receive customer requests faster
- Display customer locations clearly on the map
- Improve communication between customers and distributors
- Organize and track delivery requests
- Reduce time and effort in the delivery process
- Improve delivery accuracy and service quality

---

## Project Purpose

Gas Delivery Manager was built as part of a graduation project that turns the traditional gas delivery process into a simple Android-based experience.

The application demonstrates how authentication, maps, customer request management, Firebase database, notifications, and direct communication can be combined to create a practical delivery management app.

---

## Development Scope

This repository focuses on the manager-side flow of the system: employee login, phone verification, viewing customer requests on map, opening request details, contacting customers, updating order status, viewing all requests, and sending notifications.

The complete system also includes a user-side application where customers can create accounts, select their location, send gas refill requests, view their orders, and receive notifications.

---

## Future Improvements

- Add live distributor tracking
- Draw route between distributor and customer
- Add in-app chat
- Add estimated delivery time
- Improve UI/UX design
- Add request filtering by status
- Add delivery history
- Add admin dashboard
- Replace Firebase with a custom Laravel API
- Add better error handling
- Add English language support
- Add dark mode
- Add notification targeting by user or area

---

## Important Notes

Before running the project, make sure to:

- Add your own `google-services.json` file
- Enable Firebase Authentication
- Enable Firebase Realtime Database
- Enable Firebase Cloud Messaging
- Enable Google Maps API
- Add your own Google Maps API key

Do not upload private API keys or sensitive Firebase configuration publicly.

---

## Author

**Ibrahim Awad**  
Android Developer