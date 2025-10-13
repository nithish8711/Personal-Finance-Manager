# 💰 Personal Finance Manager

The **Personal Finance Manager** is a user-friendly application that helps individuals **track income, expenses, and savings in real-time**.  
It provides detailed insights through interactive charts, budget planning tools, and goal setting, enabling users to make smarter financial decisions.

---

## 🚀 Key Features

- **Income & Expense Tracking** – Record and categorize transactions easily  
- **Budget Creation & Monitoring** – Set spending limits and track progress  
- **Interactive Reports & Charts** – Visualize financial trends over time  
- **Savings & Goal Setting** – Plan and monitor financial goals  
- **Secure Authentication** – User login & data protection  

---

## 🛠 Technology Stack

- **Backend:** Spring Boot (Java 17+)  
- **Database:** MySQL  
- **Frontend:** React  
- **Authentication:** Spring Security (JWT-based)  
- **Visualization:** Chart.js / Recharts  

---

## ⚙️ Getting Started

### 1. Clone the repository
```bash
git clone https://github.com/nithish8711/personal-finance-manager.git
cd personal-finance-manager
2. Backend Setup (Spring Boot)
Install Java 17+ and Maven

Update src/main/resources/application.properties:

properties
Copy code
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
jwt.secret=your-secret-key
Run the backend:

bash
Copy code
mvn spring-boot:run
Default backend URL: http://localhost:8080

3. Frontend Setup (React)
Navigate to frontend folder:

bash
Copy code
cd frontend
Install dependencies:

bash
Copy code
npm install
Start the development server:

bash
Copy code
npm start
Frontend will run on http://localhost:3000

📡 API Endpoints (Sample)
POST /api/auth/register – Register new user

POST /api/auth/login – Authenticate & get JWT token

POST /api/transactions – Add new income/expense

GET /api/transactions – Fetch all transactions

GET /api/budget – Get user budget info

🤝 Contributing
Contributions are welcome!

Fork the repository

Create a feature branch

bash
Copy code
git checkout -b feature-name
Commit your changes

bash
Copy code
git commit -m "Add feature"
Push to your branch

bash
Copy code
git push origin feature-name
Open a Pull Request

📌 Future Enhancements
Export reports to PDF/Excel

AI-based expense categorization

Multi-user support with role-based access

Mobile app version (React Native / Flutter)

📜 License
This project is part of Personal Finance Manager.
Feel free to use and adapt with proper attribution.
