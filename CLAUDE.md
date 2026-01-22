# CLAUDE.md - AI Assistant Guide for Spring Repository

This document provides essential information for AI assistants (like Claude) to effectively understand and work with this codebase.

## Repository Overview

**Repository Name:** spring
**Current State:** New repository - initial setup phase
**Primary Technology:** To be determined (likely Spring Framework based on name)

## Project Structure

```
spring/
├── .git/                 # Git version control
└── CLAUDE.md            # This file
```

**Note:** This is a new repository. The structure above will be updated as the project grows.

## Technology Stack

### Expected Technologies (To be confirmed)
- **Backend Framework:** Likely Spring Boot or Spring Framework
- **Language:** Likely Java or Kotlin
- **Build Tool:** Likely Maven or Gradle
- **Database:** TBD
- **Testing:** Likely JUnit, Mockito

### Version Requirements
- TBD - Will be updated when project configuration is added

## Development Workflow

### Branch Strategy

**Current Branch:** `claude/claude-md-mkpsnsaud9iy1z51-TFbF7`
**Branch Naming Convention:** `claude/<description>-<session-id>`

#### Git Operations Best Practices

**Pushing Changes:**
```bash
# Always use -u flag for new branches
git push -u origin <branch-name>

# Branch must start with 'claude/' and end with session ID
# Network failures: Retry up to 4 times with exponential backoff (2s, 4s, 8s, 16s)
```

**Fetching/Pulling:**
```bash
# Prefer specific branch fetching
git fetch origin <branch-name>
git pull origin <branch-name>

# Network failures: Retry up to 4 times with exponential backoff
```

**Commit Message Guidelines:**
- Use clear, descriptive commit messages
- Focus on "why" rather than "what"
- Follow format: `<type>: <subject>` (e.g., "feat: add user authentication")
- Types: feat, fix, docs, refactor, test, chore

### Development Process

1. **Before Making Changes:**
   - ALWAYS read existing files before modifying them
   - Understand the codebase context
   - Check for existing patterns and conventions

2. **Making Changes:**
   - Keep changes focused and minimal
   - Avoid over-engineering
   - Don't add features beyond what's requested
   - Follow existing code style and patterns

3. **Security Considerations:**
   - Watch for OWASP Top 10 vulnerabilities
   - Avoid command injection, XSS, SQL injection
   - Validate input at system boundaries
   - Don't add unnecessary error handling for impossible scenarios

4. **Committing:**
   - Create commits only when requested
   - Stage relevant files with `git add`
   - Use meaningful commit messages
   - Run `git status` after committing to verify

## Code Conventions

### General Principles

1. **Simplicity First:**
   - Only make necessary changes
   - Avoid premature abstractions
   - Three similar lines > unnecessary abstraction
   - Don't design for hypothetical future requirements

2. **No Over-Engineering:**
   - Don't add unrequested features
   - Don't refactor surrounding code unless needed
   - Don't add excessive comments/documentation
   - Keep solutions focused on the task at hand

3. **Clean Code:**
   - Delete unused code completely (no commented code)
   - No backwards-compatibility hacks unless necessary
   - Remove unused imports/variables
   - Follow language-specific best practices

### Language-Specific Guidelines

#### Java (Expected for Spring)
- Follow Java naming conventions (camelCase, PascalCase)
- Use meaningful variable and method names
- Prefer composition over inheritance
- Keep methods small and focused
- Use dependency injection (Spring standard)

#### Testing
- Write tests when requested
- Follow AAA pattern: Arrange, Act, Assert
- Test behavior, not implementation
- Keep tests independent and repeatable

## File Organization

### Expected Structure (Spring Boot Standard)
```
src/
├── main/
│   ├── java/
│   │   └── com/example/spring/
│   │       ├── controller/    # REST controllers
│   │       ├── service/       # Business logic
│   │       ├── repository/    # Data access
│   │       ├── model/         # Domain models
│   │       ├── config/        # Configuration classes
│   │       └── Application.java
│   └── resources/
│       ├── application.properties
│       ├── application.yml
│       └── static/           # Static resources
└── test/
    └── java/                 # Test classes
```

## Common Tasks

### Starting a New Feature

1. Understand requirements
2. Use TodoWrite to plan if task is complex (3+ steps)
3. Read relevant existing code
4. Implement changes incrementally
5. Test changes
6. Commit with clear message
7. Push to designated branch

### Bug Fixes

1. Reproduce and understand the issue
2. Read the problematic code
3. Identify root cause
4. Implement minimal fix
5. Verify fix works
6. Commit and push

### Refactoring

1. Only refactor when explicitly requested
2. Understand existing code thoroughly
3. Make incremental changes
4. Ensure tests pass
5. Avoid changing functionality

## Task Management

### Using TodoWrite Tool

Use TodoWrite for:
- Complex multi-step tasks (3+ steps)
- Multiple related tasks
- Non-trivial implementations
- Tracking progress on large features

Don't use TodoWrite for:
- Single straightforward tasks
- Trivial operations
- Pure information requests

### Task States
- `pending`: Not yet started
- `in_progress`: Currently working (only ONE at a time)
- `completed`: Finished successfully

**Rules:**
- Mark tasks completed IMMEDIATELY after finishing
- Keep only ONE task in_progress at a time
- Update status in real-time
- Only mark completed when FULLY done (no errors, tests pass)

## Documentation

### When to Document

**Add documentation when:**
- Creating new public APIs
- Complex business logic needs explanation
- Non-obvious decisions require context
- Explicitly requested by user

**Don't document:**
- Self-evident code
- Simple getters/setters
- Obvious variable names
- Code you didn't change

### Documentation Style

- Keep it concise and relevant
- Explain "why" not "what"
- Update docs when changing functionality
- Use JavaDoc for public APIs

## Testing Guidelines

### Test Organization
```
src/test/java/
└── com/example/spring/
    ├── controller/    # Controller tests
    ├── service/       # Service tests
    └── repository/    # Repository tests
```

### Test Naming
- Use descriptive names: `shouldReturnUserWhenValidIdProvided()`
- Follow pattern: `should<Expected>When<Condition>`

### Test Coverage
- Test happy paths
- Test edge cases
- Test error conditions
- Don't test framework code

## Dependencies and Build

### Maven (Expected)
```xml
<!-- Common Spring Boot dependencies -->
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <!-- Add more as needed -->
</dependencies>
```

### Gradle (Alternative)
```groovy
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-web'
    // Add more as needed
}
```

## Environment Setup

### Prerequisites (Expected)
- Java 17+ (or as specified in project)
- Maven 3.6+ or Gradle 7+
- IDE: IntelliJ IDEA, Eclipse, or VS Code
- Git

### Running the Application
```bash
# Maven
./mvnw spring-boot:run

# Gradle
./gradlew bootRun
```

### Running Tests
```bash
# Maven
./mvnw test

# Gradle
./gradlew test
```

## Configuration Management

### Application Properties
- Use `application.yml` or `application.properties`
- Externalize configuration
- Use profiles for different environments (dev, test, prod)
- Never commit secrets or credentials

### Environment Variables
- Use for sensitive data
- Document required variables
- Provide example `.env.example` file

## API Design (If Applicable)

### REST Endpoints
- Use proper HTTP methods (GET, POST, PUT, DELETE)
- Follow RESTful conventions
- Use plural nouns for resources: `/api/users`, not `/api/user`
- Version APIs: `/api/v1/users`

### Request/Response
- Use DTOs for API contracts
- Validate input at controller level
- Return appropriate HTTP status codes
- Include error messages in responses

## Database (When Applicable)

### JPA/Hibernate Best Practices
- Use appropriate relationships (@OneToMany, @ManyToOne, etc.)
- Avoid N+1 query problems
- Use fetch strategies appropriately
- Create indexes for frequently queried columns

### Migrations
- Use Flyway or Liquibase for schema migrations
- Never modify existing migrations
- Keep migrations idempotent
- Test migrations thoroughly

## Error Handling

### Exception Handling
```java
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleResourceNotFound(ResourceNotFoundException ex) {
        // Return appropriate error response
    }
}
```

### Logging
- Use SLF4J with Logback
- Log levels: ERROR, WARN, INFO, DEBUG, TRACE
- Log exceptions with context
- Don't log sensitive information

## Performance Considerations

### General Guidelines
- Use caching where appropriate (@Cacheable)
- Optimize database queries
- Use pagination for large datasets
- Profile before optimizing
- Don't prematurely optimize

## Security Best Practices

### Spring Security
- Enable CSRF protection (unless API-only)
- Use proper authentication/authorization
- Secure endpoints with method-level security
- Validate and sanitize all inputs

### Common Vulnerabilities
- SQL Injection: Use parameterized queries
- XSS: Sanitize output
- CSRF: Use Spring Security defaults
- Authentication: Use strong password policies
- Authorization: Check permissions at service layer

## Troubleshooting

### Common Issues

**Port already in use:**
```bash
# Find and kill process
lsof -i :8080
kill -9 <PID>
```

**Build failures:**
- Clean build: `./mvnw clean install`
- Check dependency conflicts
- Verify Java version

**Test failures:**
- Run specific test class
- Check test data setup
- Review test logs

## AI Assistant Specific Guidelines

### Tool Usage
1. **Read before Edit:** Always read files before modifying
2. **Use Specialized Tools:** Prefer Read/Edit/Write over Bash for file operations
3. **Parallel Operations:** Run independent operations in parallel
4. **Task Agent:** Use for complex searches and explorations
5. **TodoWrite:** Track progress on multi-step tasks

### Code References
When referencing code, use format: `file_path:line_number`
Example: "Error handling in `src/main/java/com/example/Controller.java:42`"

### Communication
- Be concise and technical
- Focus on facts over validation
- Provide objective guidance
- Output text directly (not via echo/comments)
- Don't use emojis unless requested

## Project-Specific Notes

### Current State
This repository is newly created. As the codebase grows, this section should be updated with:
- Specific architectural decisions
- Custom patterns and conventions
- Domain-specific logic
- Integration details
- Deployment procedures

### Future Updates Needed
- [ ] Add actual technology stack when project is initialized
- [ ] Document chosen build tool (Maven/Gradle)
- [ ] Add dependency versions
- [ ] Document database schema
- [ ] Add API documentation
- [ ] Include deployment instructions
- [ ] Add CI/CD pipeline details

## Resources

### Spring Framework Documentation
- [Spring Boot Reference](https://spring.io/projects/spring-boot)
- [Spring Framework Documentation](https://spring.io/projects/spring-framework)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Spring Security](https://spring.io/projects/spring-security)

### Best Practices
- [OWASP Top 10](https://owasp.org/www-project-top-ten/)
- [Java Code Conventions](https://www.oracle.com/java/technologies/javase/codeconventions-contents.html)
- [REST API Design](https://restfulapi.net/)

## Changelog

### 2026-01-22
- Initial CLAUDE.md creation
- Repository initialized
- Template structure created

---

**Last Updated:** 2026-01-22
**Maintained By:** AI Assistants working on this repository
**Update Frequency:** As needed when significant changes occur

## Contributing to This Document

When updating this document:
1. Keep information accurate and current
2. Remove outdated sections
3. Add project-specific details as they emerge
4. Update the changelog
5. Keep formatting consistent
6. Ensure examples are relevant and working
