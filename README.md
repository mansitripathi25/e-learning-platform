# e-learning-platform
This is a web based E-Learning Platform built using Spring Boot for the backend and React.js for the frontend. The platform allows users to register, login , and access interactive quizzes . The application is designed to be scalable, secure, and user friendly, providing an engaging online learning experience. 
## Features
- **User Authentication & Authorization**: Secure login/signup using Spring Security and JWT.
- **Role-based Access**: Admin, Teacher, Student roles with different permissions.
- **Quiz Management**: Create, attempt, and evaluate quizzes.
- **Responsive UI**: Built using React.js for smooth user experience.
- **REST API**: Backend communicates with frontend using RESTful APIs.
## Technology Stack
- **Frontend**: React.js
- **Backend**: Spring Boot
- **Database**: MySQL
- **Security**: Spring Security, JWT
- **Tools**: Maven, VS Code, IntelliJ IDEA
## Architecture & Workflow
1. **Frontend**: React.js handles UI and communicates with backend via APIs.
2. **Backend**: Spring Boot processes requests and communicates with the database.
3. **Database**: Stores user information, quizzes, and results.
4. **Workflow**: User → Frontend → Backend → Database → Frontend → User
## Future Enhancements
- Video lectures and live class integration
- AI-based personalized learning paths
- Mobile app version
- Chat support and notifications
## How to Run

1. **Backend**
   - Go to backend folder
   - Run `mvn spring-boot:run`

2. **Frontend**
   - Go to frontend folder
   - Run `npm install` then `npm start`

3. Open [http://localhost:3000](http://localhost:3000) in browser
