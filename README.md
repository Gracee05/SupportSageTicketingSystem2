# SupportSage Ticketing System

A comprehensive ticketing system built with React/TypeScript frontend and Java Spring Boot backend.

## 🚀 Project Overview

SupportSage is a modern ticketing system designed to streamline customer support operations. It provides an intuitive interface for creating, managing, and tracking support tickets with real-time updates and comprehensive reporting.

## 🏗️ Architecture

This project follows a microservices architecture with:

- **Frontend**: React 18 + TypeScript + Vite
- **Backend**: Java Spring Boot + Maven
- **Database**: (Configure based on your setup)
- **Build Tools**: Vite, Maven

## 📁 Project Structure

```
SUPPORT SAGE TICKETING SYSTEM/
├── SupportSage Ticketing System Frontend/     # React/TypeScript frontend
│   ├── src/                                   # Source code
│   ├── public/                                # Static assets
│   ├── package.json                           # Frontend dependencies
│   └── vite.config.ts                        # Vite configuration
├── SupportSageTicketingSystem Backend/        # Java Spring Boot backend
│   └── SupportSageTicketingSystem/            # Main backend project
│       ├── src/                               # Java source code
│       ├── pom.xml                            # Maven configuration
│       └── .mvn/                              # Maven wrapper
└── README.md                                  # This file
```

## 🛠️ Prerequisites

### Frontend Requirements
- Node.js 18+ 
- npm or yarn

### Backend Requirements
- Java 17+
- Maven 3.6+
- Database (MySQL/PostgreSQL)

## 🚀 Getting Started

### Frontend Setup

1. Navigate to the frontend directory:
   ```bash
   cd "SupportSage Ticketing System Frontend"
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start the development server:
   ```bash
   npm run dev
   ```

4. Open [http://localhost:5173](http://localhost:5173) in your browser.

### Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd "SupportSageTicketingSystem Backend/SupportSageTicketingSystem"
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

4. The backend will be available at [http://localhost:8080](http://localhost:8080)

## 📋 Features

- **Ticket Management**: Create, update, and track support tickets
- **User Management**: Role-based access control
- **Real-time Updates**: Live ticket status updates
- **Reporting**: Comprehensive analytics and reporting
- **File Attachments**: Support for file uploads
- **Search & Filter**: Advanced search capabilities
- **Responsive Design**: Mobile-friendly interface

## 🔧 Configuration

### Frontend Configuration
- Environment variables can be set in `.env` files
- API endpoints are configured in the frontend configuration

### Backend Configuration
- Database connection settings in `application.properties`
- JWT configuration for authentication
- File upload settings

## 🧪 Testing

### Frontend Testing
```bash
cd "SupportSage Ticketing System Frontend"
npm run test
```

### Backend Testing
```bash
cd "SupportSageTicketingSystem Backend/SupportSageTicketingSystem"
mvn test
```

## 📦 Building for Production

### Frontend Build
```bash
cd "SupportSage Ticketing System Frontend"
npm run build
```

### Backend Build
```bash
cd "SupportSageTicketingSystem Backend/SupportSageTicketingSystem"
mvn clean package
```

## 🚀 Deployment

### Frontend Deployment
- Build the project using `npm run build`
- Deploy the `dist` folder to your web server
- Configure your web server to serve the SPA correctly

### Backend Deployment
- Build the JAR file using `mvn clean package`
- Run the JAR file: `java -jar target/SupportSageTicketingSystem-*.jar`
- Configure your production database
- Set appropriate environment variables

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

If you encounter any issues or have questions:

1. Check the existing issues in the repository
2. Create a new issue with detailed information
3. Contact the development team

## 🔄 Version History

- **v1.0.0** - Initial release with basic ticketing functionality
- **v1.1.0** - Added file attachments and advanced search
- **v1.2.0** - Enhanced reporting and analytics

---

**Built with ❤️ by the SupportSage Team**
