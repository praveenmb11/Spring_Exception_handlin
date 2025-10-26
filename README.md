This project focuses on robust Exception Handling within a Spring application. It demonstrates centralized error management strategies that prevent boilerplate try-catch blocks and provide consistent, user-friendly error responses. Specifically, it illustrates how to map different exception types to specific HTTP status codes and response bodies for a clean RESTful API or web application.

​@ControllerAdvice / @RestControllerAdvice: Centralized, global handling of exceptions across multiple controllers.
​
@ExceptionHandler: Method-level annotation to handle specific exception types within a controller or globally.

​Response Status: Using @ResponseStatus to automatically set the HTTP status code (e.g., 404 NOT FOUND, 400 BAD REQUEST) on exceptions.

​Custom Exceptions: Implementing and handling custom application-specific exceptions.
