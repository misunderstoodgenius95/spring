# Gym Management System

A comprehensive gym management application built with Spring Boot, using both PostgreSQL and MongoDB databases.

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.1
- **Databases**:
  - PostgreSQL (relational data)
  - MongoDB (workout logs and progress tracking)
- **Build Tool**: Gradle 8.5
- **Additional Libraries**: Lombok, Validation API

## Architecture

This application uses a hybrid database architecture:

- **PostgreSQL**: Stores structured data like members, memberships, payments, and class schedules
- **MongoDB**: Stores unstructured/semi-structured data like workout logs, exercises library, and progress tracking

## Prerequisites

- Java 17 or higher
- Docker and Docker Compose
- Gradle 8.5 or higher (wrapper included)

## Getting Started

### 1. Start the Databases

```bash
docker-compose up -d
```

This will start:
- PostgreSQL on port 5432
- MongoDB on port 27017

### 2. Build the Application

```bash
./gradlew build
```

### 3. Run the Application

```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080`

## Database Configuration

### PostgreSQL
- **Host**: localhost:5432
- **Database**: gymdb
- **Username**: gymuser
- **Password**: gympass

### MongoDB
- **Host**: localhost:27017
- **Database**: gym_workouts

## API Endpoints

### Members API (`/api/v1/members`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/members` | Create a new member |
| GET | `/api/v1/members` | Get all members |
| GET | `/api/v1/members?active=true` | Get active members only |
| GET | `/api/v1/members/{id}` | Get member by ID |
| GET | `/api/v1/members/email/{email}` | Get member by email |
| GET | `/api/v1/members/search?name={name}` | Search members by name |
| PUT | `/api/v1/members/{id}` | Update member |
| PATCH | `/api/v1/members/{id}/deactivate` | Deactivate member |
| DELETE | `/api/v1/members/{id}` | Delete member |

#### Member Request Body Example:
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@email.com",
  "phone": "+1234567890",
  "dateOfBirth": "1990-01-15",
  "gender": "MALE",
  "address": "123 Main St, City, State",
  "emergencyContact": "Jane Doe",
  "emergencyPhone": "+1234567891",
  "medicalNotes": "No known allergies"
}
```

### Memberships API (`/api/v1/memberships`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/memberships` | Create a new membership |
| GET | `/api/v1/memberships` | Get all memberships |
| GET | `/api/v1/memberships/{id}` | Get membership by ID |
| GET | `/api/v1/memberships/member/{memberId}` | Get memberships by member ID |
| GET | `/api/v1/memberships/member/{memberId}?activeOnly=true` | Get active memberships for a member |
| GET | `/api/v1/memberships/expiring?daysAhead=30` | Get expiring memberships |
| PUT | `/api/v1/memberships/{id}` | Update membership |
| PATCH | `/api/v1/memberships/{id}/use-session` | Increment session usage |
| PATCH | `/api/v1/memberships/{id}/cancel` | Cancel membership |
| DELETE | `/api/v1/memberships/{id}` | Delete membership |

#### Membership Types:
- MONTHLY
- QUARTERLY
- SEMI_ANNUAL
- ANNUAL
- DAY_PASS
- PERSONAL_TRAINING_10
- PERSONAL_TRAINING_20
- PERSONAL_TRAINING_30

### Payments API (`/api/v1/payments`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/payments` | Create a new payment |
| GET | `/api/v1/payments` | Get all payments |
| GET | `/api/v1/payments/{id}` | Get payment by ID |
| GET | `/api/v1/payments/member/{memberId}` | Get payments by member ID |
| GET | `/api/v1/payments/date-range?startDate=...&endDate=...` | Get payments by date range |
| GET | `/api/v1/payments/revenue?startDate=...&endDate=...` | Get total revenue |
| PATCH | `/api/v1/payments/{id}/complete?transactionId=...` | Complete payment |
| PATCH | `/api/v1/payments/{id}/refund` | Refund payment |
| DELETE | `/api/v1/payments/{id}` | Delete payment |

#### Payment Request Body Example:
```json
{
  "member": {
    "id": 1
  },
  "membership": {
    "id": 1
  },
  "amount": 99.99,
  "paymentMethod": "CREDIT_CARD",
  "paymentType": "MEMBERSHIP_FEE",
  "notes": "Monthly membership payment"
}
```

### Schedules API (`/api/v1/schedules`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/schedules` | Create a new schedule |
| GET | `/api/v1/schedules` | Get all schedules |
| GET | `/api/v1/schedules/{id}` | Get schedule by ID |
| GET | `/api/v1/schedules/member/{memberId}` | Get schedules by member ID |
| GET | `/api/v1/schedules/member/{memberId}/upcoming` | Get upcoming member schedules |
| GET | `/api/v1/schedules/available` | Get available classes |
| GET | `/api/v1/schedules/trainer/{trainerName}` | Get schedules by trainer |
| GET | `/api/v1/schedules/date-range?startTime=...&endTime=...` | Get schedules by date range |
| PUT | `/api/v1/schedules/{id}` | Update schedule |
| PATCH | `/api/v1/schedules/{id}/enroll` | Enroll member in class |
| PATCH | `/api/v1/schedules/{id}/cancel-enrollment` | Cancel enrollment |
| DELETE | `/api/v1/schedules/{id}` | Delete schedule |

#### Class Types:
- YOGA, PILATES, SPINNING, ZUMBA, CROSSFIT, BOXING, CARDIO, STRENGTH_TRAINING, FUNCTIONAL_TRAINING, PERSONAL_TRAINING, GROUP_FITNESS, SWIMMING, MARTIAL_ARTS, OTHER

### Workout Logs API (`/api/v1/workout-logs`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/workout-logs` | Create a new workout log |
| GET | `/api/v1/workout-logs` | Get all workout logs |
| GET | `/api/v1/workout-logs/{id}` | Get workout log by ID |
| GET | `/api/v1/workout-logs/member/{memberId}` | Get workout logs by member ID |
| GET | `/api/v1/workout-logs/member/{memberId}/date-range?startDate=...&endDate=...` | Get workout logs by date range |
| GET | `/api/v1/workout-logs/member/{memberId}/type/{workoutType}` | Get workout logs by type |
| GET | `/api/v1/workout-logs/member/{memberId}/count` | Get workout count |
| PUT | `/api/v1/workout-logs/{id}` | Update workout log |
| DELETE | `/api/v1/workout-logs/{id}` | Delete workout log |

#### Workout Log Request Body Example:
```json
{
  "memberId": 1,
  "workoutDate": "2026-01-22T10:00:00",
  "workoutName": "Upper Body Strength",
  "durationMinutes": 60,
  "caloriesBurned": 350,
  "workoutType": "STRENGTH",
  "difficultyLevel": "INTERMEDIATE",
  "exercises": [
    {
      "exerciseName": "Bench Press",
      "sets": 4,
      "reps": 10,
      "weightKg": 80,
      "completed": true
    },
    {
      "exerciseName": "Pull-ups",
      "sets": 3,
      "reps": 12,
      "completed": true
    }
  ],
  "notes": "Great workout, felt strong"
}
```

### Exercises API (`/api/v1/exercises`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/exercises` | Create a new exercise |
| GET | `/api/v1/exercises` | Get all exercises |
| GET | `/api/v1/exercises/{id}` | Get exercise by ID |
| GET | `/api/v1/exercises/category/{category}` | Get exercises by category |
| GET | `/api/v1/exercises/difficulty/{difficulty}` | Get exercises by difficulty |
| GET | `/api/v1/exercises/search?name={name}` | Search exercises by name |
| GET | `/api/v1/exercises/muscle/{muscle}` | Get exercises by target muscle |
| GET | `/api/v1/exercises/equipment/{equipment}` | Get exercises by equipment |
| GET | `/api/v1/exercises/compound` | Get compound exercises |
| PUT | `/api/v1/exercises/{id}` | Update exercise |
| DELETE | `/api/v1/exercises/{id}` | Delete exercise |

### Progress Tracking API (`/api/v1/progress-tracking`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/progress-tracking` | Create new progress tracking |
| GET | `/api/v1/progress-tracking` | Get all progress trackings |
| GET | `/api/v1/progress-tracking/{id}` | Get progress tracking by ID |
| GET | `/api/v1/progress-tracking/member/{memberId}` | Get progress trackings by member ID |
| GET | `/api/v1/progress-tracking/member/{memberId}/latest` | Get latest progress tracking |
| GET | `/api/v1/progress-tracking/member/{memberId}/date-range?startDate=...&endDate=...` | Get progress trackings by date range |
| GET | `/api/v1/progress-tracking/member/{memberId}/count` | Get progress tracking count |
| PUT | `/api/v1/progress-tracking/{id}` | Update progress tracking |
| DELETE | `/api/v1/progress-tracking/{id}` | Delete progress tracking |

#### Progress Tracking Request Body Example:
```json
{
  "memberId": 1,
  "measurementDate": "2026-01-22",
  "bodyMeasurements": {
    "weightKg": 75.5,
    "heightCm": 180,
    "bodyFatPercentage": 15.2,
    "muscleMassKg": 60.5,
    "chestCm": 100,
    "waistCm": 85,
    "hipsCm": 95
  },
  "fitnessMetrics": {
    "restingHeartRate": 60,
    "pushUps": 50,
    "pullUps": 15,
    "plankSeconds": 120
  },
  "monthlyWorkouts": 20,
  "totalCaloriesBurned": 8500,
  "notes": "Good progress this month"
}
```

## Error Handling

The API returns standard HTTP status codes:

- `200 OK`: Successful request
- `201 Created`: Resource created successfully
- `204 No Content`: Successful request with no response body
- `400 Bad Request`: Invalid request data
- `404 Not Found`: Resource not found
- `409 Conflict`: Conflicting state
- `500 Internal Server Error`: Server error

Error Response Format:
```json
{
  "status": 404,
  "message": "Member not found with id: 123",
  "timestamp": "2026-01-22T10:00:00"
}
```

## Project Structure

```
src/
├── main/
│   ├── java/com/gym/management/
│   │   ├── controller/          # REST controllers
│   │   ├── service/             # Business logic
│   │   ├── repository/
│   │   │   ├── postgres/        # JPA repositories
│   │   │   └── mongo/           # MongoDB repositories
│   │   ├── model/
│   │   │   ├── postgres/        # JPA entities
│   │   │   └── mongo/           # MongoDB documents
│   │   ├── exception/           # Exception handling
│   │   └── GymManagementApplication.java
│   └── resources/
│       └── application.yml      # Configuration
└── test/                        # Test classes
```

## Testing the API

You can test the API using tools like:
- **Postman**: Import the endpoints and test
- **cURL**: Command-line testing
- **HTTPie**: User-friendly CLI HTTP client

Example cURL request:
```bash
# Create a member
curl -X POST http://localhost:8080/api/v1/members \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@email.com",
    "phone": "+1234567890",
    "dateOfBirth": "1990-01-15",
    "gender": "MALE",
    "address": "123 Main St",
    "emergencyContact": "Jane Doe",
    "emergencyPhone": "+1234567891"
  }'

# Get all members
curl http://localhost:8080/api/v1/members
```

## Development

### Running Tests
```bash
./gradlew test
```

### Building for Production
```bash
./gradlew clean build
```

### Stopping the Databases
```bash
docker-compose down
```

### Removing Database Volumes
```bash
docker-compose down -v
```

## Database Schema

### PostgreSQL Tables
- **members**: Core member information
- **memberships**: Membership plans and subscriptions
- **payments**: Payment transactions
- **schedules**: Class schedules and enrollments

### MongoDB Collections
- **workout_logs**: Individual workout session logs
- **exercises**: Exercise library with instructions
- **progress_tracking**: Member progress measurements over time

## Features

- ✅ Member management with full CRUD operations
- ✅ Flexible membership plans (monthly, annual, personal training packages)
- ✅ Payment processing and revenue tracking
- ✅ Class scheduling and enrollment management
- ✅ Detailed workout logging with exercise sets and reps
- ✅ Exercise library with categories and difficulty levels
- ✅ Progress tracking with body measurements and fitness metrics
- ✅ Comprehensive validation and error handling
- ✅ RESTful API design
- ✅ Docker support for easy database setup

## Future Enhancements

- Authentication and authorization (Spring Security)
- Email notifications for expiring memberships
- Automated billing and payment reminders
- Mobile app integration
- Workout plan templates
- Trainer management system
- Equipment inventory tracking
- Reports and analytics dashboard

## License

This project is open source and available under the MIT License.

## Contact

For questions or support, please open an issue in the repository.
