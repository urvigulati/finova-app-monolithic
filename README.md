# Finova Financial Retirement Planning Application

A comprehensive Spring Boot application for retirement planning and financial management, modeled after the Finova Financial platform. This application provides users with tools to manage retirement contributions, track income sources, and plan for their financial future.

## 🌟 Features

### Authentication & Security
- Secure login with Spring Security
- Session management and user authentication
- Password encryption with BCrypt
- Remember Me functionality

### Dashboard & Overview
- Personalized retirement income projections
- Account balance tracking with real-time updates
- Goal progress monitoring with visual indicators
- Status tracking (On Track, Behind Schedule, etc.)

### Retirement Planning Tools
- **Contributions Management**: Adjust pre-tax and Roth contribution percentages
- **Income Sources**: Track multiple retirement income streams (401k, IRA, Pension)
- **Retirement Planner**: Set timeline and financial goals with projection calculations
- **Social Security Estimator**: Calculate benefits at different claiming ages (62, 67, 70)
- **Investment Strategy**: View and manage portfolio allocation with risk assessment
- **Retirement Calculator**: Advanced scenario planning with what-if analysis
- **Profile Management**: Personal and financial information with automatic calculations

### User Interface
- Responsive design matching Finova Financial branding
- Modern UI with orange and blue color scheme
- Mobile-friendly interface
- Intuitive navigation and user experience

## 🛠️ Technology Stack

- **Backend**: Spring Boot 3.1.5, Java 17
- **Security**: Spring Security with Form-based authentication
- **Database**: H2 (in-memory) for development, easily configurable for production databases
- **Frontend**: Thymeleaf templates with modern CSS
- **Build Tool**: Maven
- **Styling**: Custom CSS with Finova Financial brand colors and responsive design

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Web browser (Chrome, Firefox, Safari, Edge)

## 🚀 Quick Start

### 1. Clone or Download the Project

```bash
git clone <repository-url>
cd finova-retirement-app
```

### 2. Build the Application

```bash
mvn clean compile
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

### 4. Access the Application

Open your web browser and navigate to:
```
http://localhost:8080
```

### 5. Login with Demo Credentials

The application comes with pre-configured demo users:

**User 1 (General Demo)**
- Username: `demo`
- Password: `password`

**User 2 (Chris Smith - matches UI screenshots)**
- Username: `chris.smith`
- Password: `password`

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/finova/retirement/
│   │   ├── FinovaRetirementApplication.java     # Main application class
│   │   ├── config/
│   │   │   ├── SecurityConfig.java            # Security configuration
│   │   │   └── DataInitializer.java           # Sample data setup
│   │   ├── controller/
│   │   │   ├── AuthController.java            # Authentication endpoints
│   │   │   ├── DashboardController.java       # Main dashboard
│   │   │   └── PlanningToolsController.java   # Planning tools pages
│   │   ├── model/
│   │   │   ├── User.java                      # User entity
│   │   │   ├── RetirementAccount.java         # Account entity
│   │   │   ├── Contribution.java              # Contribution entity
│   │   │   └── IncomeSource.java              # Income source entity
│   │   ├── repository/
│   │   │   └── UserRepository.java            # User data access
│   │   └── service/
│   │       └── CustomUserDetailsService.java # Authentication service
│   └── resources/
│       ├── static/css/
│       │   └── style.css                      # Application styles
│       ├── templates/
│       │   ├── login.html                     # Login page
│       │   ├── dashboard.html                 # Main dashboard
│       │   ├── planning-tools.html            # Planning tools overview
│       │   ├── contributions.html             # Contributions management
│       │   ├── income-sources.html            # Income sources page
│       │   ├── retirement-planner.html        # Retirement timeline planner
│       │   ├── social-security.html           # Social Security estimator
│       │   ├── investment-strategy.html       # Portfolio allocation
│       │   ├── retirement-calculator.html     # Advanced calculator
│       │   └── profile.html                   # User profile management
│       └── application.properties             # Configuration file
```

## 🎨 UI/UX Design

The application closely follows the Finova Financial design system:

### Color Palette
- **Primary Orange**: #FF6A35 (Finova brand color)
- **Primary Blue**: #1E88E5 (Secondary brand color)
- **Accent Teal**: #26A69A
- **Neutral Grays**: #424242, #757575, #E0E0E0, #F5F5F5

### Design Elements
- Clean, modern interface with card-based layouts
- Responsive grid systems for mobile compatibility
- Consistent typography and spacing
- Interactive hover effects and smooth transitions
- Professional color schemes matching financial services standards

## 🔧 Configuration

### Database Configuration

By default, the application uses H2 in-memory database. For production, update `application.properties`:

```properties
# Production Database Example (PostgreSQL)
spring.datasource.url=jdbc:postgresql://localhost:5432/finovaretirement
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### Security Configuration

Customize authentication settings in `SecurityConfig.java`:
- Session timeout
- Remember me duration  
- Password encoding strength
- Login/logout URLs

### Application Properties

Key configuration options in `application.properties`:
- Server port and context path
- Database connection settings
- Logging levels
- Thymeleaf template settings
- Security configurations

## 📊 Sample Data

The application includes sample data for demonstration:

### Users
- **Demo User**: Basic user for testing functionality
- **Chris Smith**: User with sample retirement account data matching the UI screenshots

### Retirement Data
- 401(a) Plan: $106,965.67 balance
- Monthly Income Projection: $6,965
- Monthly Goal: $6,210
- Various contribution types (Pre-tax, Roth, Employer Match)
- Multiple income sources (401k, IRA, Pension)

## 🔍 API Endpoints

### Authentication
- `GET /login` - Login page
- `POST /login` - Process login
- `GET /logout` - Logout

### Main Application
- `GET /` - Redirect to dashboard
- `GET /dashboard` - Main retirement overview
- `GET /tools` - Planning tools overview
- `GET /contributions` - Contributions management
- `POST /contributions/update` - Update contributions
- `GET /income-sources` - Income sources page
- `GET /retirement-planner` - Retirement planning with timeline
- `POST /retirement-planner/calculate` - Calculate retirement projections
- `GET /social-security` - Social Security benefits estimator
- `POST /social-security/calculate` - Calculate SS benefits
- `GET /investment-strategy` - Investment portfolio management
- `GET /retirement-calculator` - Advanced retirement calculator
- `GET /profile` - User profile management
- `POST /profile/update` - Update user profile

### Development Tools
- `GET /h2-console` - Database console (development only)

## 🧪 Testing

### Manual Testing
1. Start the application
2. Navigate to the login page
3. Test authentication with provided credentials
4. Explore different pages and functionality
5. Test responsive design on different screen sizes

### Test Scenarios
- Login/logout functionality
- Dashboard data display
- Navigation between pages
- Form submissions
- Responsive design on mobile devices

## 🚀 Production Deployment

### Packaging for Production

```bash
mvn clean package
```

This creates a JAR file in the `target/` directory.

### Running the JAR

```bash
java -jar target/retirement-app-1.0.0.jar
```

### Production Considerations

1. **Database**: Replace H2 with a production database (PostgreSQL, MySQL, etc.)
2. **Security**: 
   - Use environment variables for sensitive configuration
   - Enable HTTPS in production
   - Configure proper session management
3. **Logging**: Configure appropriate logging levels
4. **Performance**: Enable caching where appropriate
5. **Monitoring**: Add application monitoring and health checks

## 🤝 Contributing

### Code Style
- Follow Java coding conventions
- Use meaningful variable and method names
- Include JavaDoc comments for public methods
- Maintain consistent indentation and formatting

### Adding New Features
1. Create appropriate model classes
2. Add repository interfaces
3. Implement service layer logic
4. Create controllers with proper mapping
5. Design Thymeleaf templates
6. Add corresponding CSS styles
7. Test functionality thoroughly

## 📝 License

This project is created for educational and demonstration purposes.

## 🆘 Troubleshooting

### Common Issues

**Port Already in Use**
```bash
# Change port in application.properties
server.port=8081
```

**Database Issues**
```bash
# Access H2 console at: http://localhost:8080/h2-console
# JDBC URL: jdbc:h2:mem:finovaretirement
# Username: sa
# Password: (leave empty)
```

**Login Problems**
- Verify demo credentials: demo/password or chris.smith/password
- Check console for authentication errors
- Ensure database is properly initialized

### Development Tools

**Live Reload**: The application supports Spring Boot DevTools for automatic restart during development.

**Debugging**: Enable debug logging by setting `logging.level.com.finova.retirement=DEBUG`

## 📞 Support

For questions or issues:
1. Check the troubleshooting section above
2. Review application logs in the console
3. Verify configuration settings
4. Test with provided demo credentials

---

**Built with ❤️ using Spring Boot and modern web technologies**
