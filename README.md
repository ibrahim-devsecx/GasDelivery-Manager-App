\# Gas Delivery Manager



\*\*Gas Delivery Manager\*\* is an Android application designed for gas delivery employees and distributors.



This repository represents the \*\*Manager / Employee side\*\* of the Gas Delivery system.



The app allows the manager or employee to receive gas refill requests from users, view customer locations on Google Maps, manage submitted requests, contact customers directly, update order status, and send notifications to users.



\---



\## Features



\- Splash screen

\- Employee login using phone number

\- Phone number verification

\- View customer gas requests on Google Maps

\- Display multiple customer locations using gas markers

\- View selected customer request details

\- Show customer name, phone number, gender, date, and time

\- Contact customers directly through WhatsApp

\- Update order status:

&#x20; - Pending

&#x20; - Delivered

\- View all submitted customer requests

\- Send custom notifications to users

\- Receive notification when a new gas request is submitted

\- Arabic user interface

\- Google Maps integration



\---



\## Screenshots



<table align="center">

&#x20; <tr>

&#x20;   <td align="center">

&#x20;     <img src="screenshots/splash\_manager.jpg" alt="Splash Screen" width="220"/>

&#x20;   </td>

&#x20;   <td align="center">

&#x20;     <img src="screenshots/login\_manager.jpg" alt="Login Screen" width="220"/>

&#x20;   </td>

&#x20; </tr>

&#x20; <tr>

&#x20;   <td align="center"><b>Splash Screen</b></td>

&#x20;   <td align="center"><b>Login Screen</b></td>

&#x20; </tr>



&#x20; <tr>

&#x20;   <td align="center">

&#x20;     <img src="screenshots/map\_requests.jpg" alt="Requests Map Screen" width="220"/>

&#x20;   </td>

&#x20;   <td align="center">

&#x20;     <img src="screenshots/request\_details.jpg" alt="Request Details Screen" width="220"/>

&#x20;   </td>

&#x20; </tr>

&#x20; <tr>

&#x20;   <td align="center"><b>Requests Map</b></td>

&#x20;   <td align="center"><b>Request Details</b></td>

&#x20; </tr>



&#x20; <tr>

&#x20;   <td align="center">

&#x20;     <img src="screenshots/all\_requests.jpg" alt="All Requests Screen" width="220"/>

&#x20;   </td>

&#x20;   <td align="center">

&#x20;     <img src="screenshots/send\_notification.jpg" alt="Send Notification Screen" width="220"/>

&#x20;   </td>

&#x20; </tr>

&#x20; <tr>

&#x20;   <td align="center"><b>All Requests</b></td>

&#x20;   <td align="center"><b>Send Notification</b></td>

&#x20; </tr>



&#x20; <tr>

&#x20;   <td align="center">

&#x20;     <img src="screenshots/notification.jpg" alt="Notification Screen" width="220"/>

&#x20;   </td>

&#x20; </tr>

&#x20; <tr>

&#x20;   <td align="center"><b>Notification</b></td>

&#x20; </tr>

</table>



\---



\## Tech Stack



\- Android

\- Java

\- XML Views

\- Firebase Authentication

\- Firebase Realtime Database

\- Firebase Cloud Messaging

\- Google Maps Platform APIs

\- Google Maps SDK

\- Retrofit

\- Android Studio

\- WhatsApp Intent



\---



\## App Flow



```text

Splash Screen

&#x20;     ↓

Employee Login

&#x20;     ↓

Phone Verification

&#x20;     ↓

Requests Map

&#x20;     ↓

Select Customer Request

&#x20;     ↓

Request Details

&#x20;     ↓

Update Status / Contact Customer

&#x20;     ↓

All Requests / Send Notification

```



\---



\## How It Works



1\. The employee opens the application.

2\. The splash screen appears before moving to the login screen.

3\. The employee logs in using a phone number.

4\. The phone number is verified using Firebase Authentication.

5\. The app displays customer gas requests on Google Maps.

6\. Each customer request appears as a gas marker on the map.

7\. When the employee selects a request, the app shows the customer details.

8\. The employee can contact the customer directly through WhatsApp.

9\. The employee can update the request status.

10\. The employee can view all submitted customer requests.

11\. The employee can send custom notifications to users.

12\. Users receive notifications through Firebase Cloud Messaging.



\---



\## Main Screens



\### Splash Screen



Displays the \*\*Gas Delivery Manager\*\* logo when the application starts.



\### Login Screen



Allows the employee or manager to log in using a phone number.



\### Requests Map Screen



Displays all customer gas requests on Google Maps.



Each request is represented by a gas marker, making it easier for the employee to identify customer locations.



\### Request Details Screen



Shows full information about the selected customer request, including:



\- Customer name

\- Phone number

\- Gender

\- Date

\- Time

\- Request status

\- Customer location on the map



The employee can also contact the customer directly through WhatsApp.



\### All Requests Screen



Displays all submitted customer requests in a list or grid format.



Each request includes:



\- Phone number

\- Date

\- Time



\### Send Notification Screen



Allows the manager or employee to send a custom notification to users.



The employee can enter:



\- Notification title

\- Notification message



\### Notification Screen



Shows the notification received by the user after it is sent from the manager app.



\---



\## Main Components



\### Authentication



Responsible for:



\- Logging in employees

\- Verifying phone numbers

\- Managing the employee session



\### Map Management



Responsible for:



\- Displaying Google Maps

\- Showing customer request locations

\- Adding gas markers on the map

\- Handling marker selection

\- Opening request details



\### Requests Management



Responsible for:



\- Loading all customer requests

\- Displaying request date and time

\- Showing request status

\- Updating request status when needed



\### Request Details



Responsible for:



\- Displaying selected customer information

\- Showing customer location

\- Showing order status

\- Allowing direct contact with the customer



\### Notifications



Responsible for:



\- Sending notifications to users

\- Receiving Firebase Cloud Messaging notifications

\- Building notification request data

\- Sending notification requests using Retrofit and FCM



\---



\## Firebase Usage



Firebase is used as the main backend service for the application.



\### Firebase Authentication



Used for employee phone number login and verification.



\### Firebase Realtime Database



Used to store and retrieve:



\- Customer requests

\- User information

\- Request status

\- Location data

\- Manager information



\### Firebase Cloud Messaging



Used to send notifications from the manager app to users.



\---



\## Google Maps Usage



Google Maps is used to:



\- Display customer locations

\- Show gas request markers

\- Help the employee view nearby customer requests

\- Display the selected customer location inside the request details screen



\---



\## Retrofit Usage



Retrofit is used to send notification requests to Firebase Cloud Messaging.



The app prepares the notification data and sends it through an API request to notify users about offers, updates, or order-related messages.



\---



\## Project Goals



This project was developed to:



\- Make gas delivery management easier

\- Help distributors receive customer requests faster

\- Display customer locations clearly on the map

\- Improve communication between customers and distributors

\- Organize submitted gas requests

\- Reduce time and effort in the delivery process

\- Improve delivery accuracy and service quality



\---



\## Project Purpose



\*\*Gas Delivery Manager\*\* was built as part of the Gas Delivery graduation project.



The manager app focuses on helping employees and distributors receive, organize, track, and manage customer gas refill requests using Firebase, Google Maps, and notifications.



\---



\## Development Scope



This repository focuses on the manager-side flow of the system:



\- Employee login

\- Phone verification

\- Viewing customer requests on map

\- Viewing request details

\- Contacting customers

\- Updating order status

\- Viewing all requests

\- Sending notifications to users



The complete system also includes a user-side application where customers can create accounts, select their location, send gas refill requests, view their orders, and receive notifications.



\---



\## Future Improvements



\- Add live tracking for distributors

\- Draw route between employee and customer

\- Add in-app chat between customer and distributor

\- Add estimated delivery time

\- Add request filtering by status

\- Add delivery history

\- Add admin dashboard

\- Improve UI/UX design

\- Add English language support

\- Add dark mode

\- Replace Firebase with a custom Laravel/PHP API

\- Add better error handling

\- Add notification targeting by user or area



\---



\## Important Notes



Before running the project, make sure to:



\- Add your own `google-services.json` file

\- Enable Firebase Authentication

\- Enable Firebase Realtime Database

\- Enable Firebase Cloud Messaging

\- Enable Google Maps API

\- Add your own Google Maps API key



Do not upload private API keys or sensitive Firebase configuration publicly.



\---



\## App Type



This application is the \*\*Manager / Employee side\*\* of the Gas Delivery system.



It works together with the user application, where customers submit gas refill requests and the manager app receives and manages those requests.



\---



\## Author



\*\*Ibrahim Awad\*\*  

Android Developer

