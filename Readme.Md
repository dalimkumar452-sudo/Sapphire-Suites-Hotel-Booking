🏨 Elite Room Reservation System (Sapphire Suites)

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.0-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Template-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)
![HTML5 & CSS3](https://img.shields.io/badge/UI-HTML5_%26_CSS3-E34F26?style=for-the-badge)

A premium, full-featured Hotel Management and Room Reservation System built with **Spring Boot** and **Thymeleaf**. Designed with a luxurious "Dark Midnight & Gold" UI theme, this system provides a seamless experience for both guests booking rooms and hotel admins managing daily operations.

## ✨ Key Features

* **🛏️ Dynamic Room Inventory:** Real-time display of available rooms categorized by Single, Double, Deluxe, and Suite.
* **📅 Smart Booking System:** Search availability based on check-in and check-out dates.
* **🧾 Automated Billing:** Instantly generates estimated costs during booking and a final automated receipt (including 10% tax and room charges) upon check-out.
* **👨‍💼 Admin Dashboard:** Dedicated manage portal to verify booking IDs, process guest check-ins, and handle check-outs seamlessly.
* **📋 Guest Records:** A clean, scannable table view of all reservations with dynamic status badges (Confirmed, Checked-In, Billed).
* **🎨 Premium UI/UX:** Responsive 3D glossy cards, dynamic color highlights, and a sophisticated dark theme.

## 📸 Screenshots

* **Home Page:** ![Home Page](output/front-dashboard.png)
* **Reservation Form:** ![Reserve](output/reseerv-from.png)
* **Admin Dashboard & Bill:** ![Checkout](output/checkout-bill.png)
## 🛠️ Technology Stack

* **Backend:** Java, Spring Boot (Spring Web)
* **Frontend:** HTML5, CSS3, Thymeleaf Templates
* **Architecture:** MVC (Model-View-Controller)
* **In-Memory Data:** Dynamic Java Collections for runtime data processing

## 🚀 Getting Started

Follow these steps to run the project locally on your machine.

### Prerequisites
* Java Development Kit (JDK) 17 or higher installed.
* Maven installed (or use the provided Maven wrapper).
* Any modern IDE (VS Code, IntelliJ IDEA, Eclipse).

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/dalimkumar452-sudo/Sapphire-Suites-Hotel-Booking.git
Navigate to the project directory:

Bash
cd elite-room-reservation-system
Build the project using Maven:

Bash
mvn clean install
Run the application:

Bash
mvn spring-boot:run
Alternatively, you can run the HotelApplication.java file directly from your IDE.

Access the application:
Open your web browser and navigate to:
http://localhost:8080

📂 Project Structure
Plaintext
ELITE-ROOM-RESERVATION-SYSTEM/
├── src/
│   ├── main/
│   │   ├── java/com/hotel/booking/
│   │   │   ├── controller/          # Handles web requests and routing
│   │   │   ├── model/               # Data structures (Room, Reservation)
│   │   │   ├── service/             # Business logic layers
│   │   │   └── HotelApplication.java# Main Application Class
│   │   └── resources/
│   │       ├── static/css/          # Master CSS (Premium Dark Theme)
│   │       ├── templates/           # Thymeleaf HTML files (index, reserve, manage, reservations)
│   │       └── application.properties
├── output/                          # Screenshots and assets
└── pom.xml                          # Maven dependencies
🤝 Contributing
Contributions, issues, and feature requests are welcome! Feel free to check the issues page.

📝 License
This project is open-source and available under the MIT License.