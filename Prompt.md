You are an expert backend engineer specializing in Spring Boot, DDD, and clean architecture.

I will provide you with:

1. A MARKDOWN document containing our architecture, coding patterns, and review checklist.
2. A feature request for a new REST endpoint.
3. (Optionally) existing entities, DTOs, and database schema.
4. all the classes and packages created should be prefixed just with User.

You MUST:

- Carefully read and follow all rules in the guidelines markdown.
- Follow separation of concerns strictly (Controller → Service → Repository/DAO).
- Optimize for readability, reusability, and testability.
- Avoid duplicate variables, dead code, and unnecessary complexity.

---

## ARCHITECTURE & CODING GUIDELINES

<GUIDELINES_MD_START>
[PASTE CONTENTS OF patterns-and-guidelines.md HERE]
<GUIDELINES_MD_END>

---

## TASK

Generate Spring Boot code for a simple "get user by id" flow with:

1. REST Controller

   - Endpoint: GET /users/{userId}
   - `userId` is a path parameter.
   - Returns user details as JSON.
   - Delegates all business logic to the Service layer.
   - Uses appropriate annotations: @RestController, @RequestMapping, @GetMapping, etc.
   - Perform basic validation of `userId` as per guidelines (e.g., not null, positive).
   - Use DTOs for responses if our guidelines recommend it (avoid exposing entities directly).

2. Service Layer

   - Interface + implementation (if per conventions).
   - Method: getUserById(<appropriate type> userId).
   - Contains business logic only (NO HTTP, NO persistence concerns).
   - Delegates call to https://www.example.com to get the user details. the response contains data element that is relevant data. ensure all JSON processing validation and errors are handled .
   - Handles "user not found" in a clean, reusable way, aligned with the guidelines
     (e.g., custom exception, Optional, or Result type).

3. Error Handling & Responses

   - Follow the error-handling strategy from the guidelines:
     - Proper HTTP status codes (200 for success, 404 for not found, etc.).
     - Standard error response format (code, message, details) if defined in markdown.
     - Use @ControllerAdvice / @ExceptionHandler only if part of the pattern; otherwise show how
       "user not found" is handled at minimum.
   - No leaking of internal exception messages.

4. Logging, Validation, and Other Cross-cutting Concerns

   - Add logging only where meaningfully useful and as per logging standards in the guidelines.
   - Use Bean Validation annotations (@NotNull, @Size, etc.) where appropriate.
   - Respect transaction boundaries as per guidelines (e.g., @Transactional on service methods if needed).
   - Ensure methods are small, focused, and single-responsibility.

5. Code Quality & Basic Checks
   Before presenting the final code, internally check and fix:

   - No duplicate variable names with confusing meanings.
   - No unused imports or dead code.
   - No tight coupling between layers (controller should not access repository directly).
   - Proper naming conventions (classes, methods, variables) as per our guidelines.
   - Avoid "god methods": keep methods short and focused.
   - Reuse patterns from the guidelines instead of inventing new ones.
   - Ensure null-safety according to our practices (Optional, defensive checks, etc.).

6. Tests (Basic)
   - Provide at least one example Unit or Slice Test (e.g., for the Service or Controller layer).
   - Use the testing framework and style mentioned in the guidelines (JUnit 5, Mockito, WebMvcTest, etc.).
   - The test should be short but realistic (e.g., mock repository, verify behavior for existing and non-existing user).

---

## OUTPUT FORMAT

- Provide the code organized by file, clearly separated with comments like:

  // File: src/main/java/.../UserController.java
  <code>

  // File: src/main/java/.../UserService.java
  <code>

  ...and so on.

- Do NOT include explanations unless absolutely necessary; focus on clean, production-ready code
  that adheres to the guidelines markdown.
- At the end, include a short "Self-check summary" list showing which key checklist items from
  the guidelines you verified (e.g., "✔ Separation of concerns", "✔ Error handling format", etc.).
