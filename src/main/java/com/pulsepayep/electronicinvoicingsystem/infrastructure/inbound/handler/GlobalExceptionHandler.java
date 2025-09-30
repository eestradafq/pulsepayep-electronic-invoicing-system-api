package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.handler;

import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.AccountCredentialsExpiredException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.AccountExpiredException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.AccountInactiveException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.AccountLockedException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.CategoryClientException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.CategoryNotFoundException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.EmailAlreadyExistException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.InvalidOrRevokedRefreshTokenException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.InvalidUsernameOrPasswordException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.LoginTooManyAttemptsException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.PasswordAndConfirmNotMatchException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.ProductNotFoundException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.RefreshTokenExpiredException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.RefreshTokenTooManyAttemptsException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.UserNotFoundException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.UsernameAlreadyExistException;
import com.pulsepayep.electronicinvoicingsystem.domain.util.ConstantUtils;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
  private final ExceptionProperties exceptionProperties;

  @ExceptionHandler({CategoryClientException.class})
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ExceptionPayload handleInternalServerError(Exception ex) {
    Map<String, String> errorMap =
        this.exceptionProperties.getErrors().get(ex.getClass().getSimpleName());

    return ExceptionPayload.builder()
        .code(errorMap.get(ConstantUtils.CODE))
        .message(errorMap.get(ConstantUtils.MESSAGE))
        .recommendation(errorMap.get(ConstantUtils.RECOMMENDATION))
        .traceId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now().toString())
        .build();
  }

  @ExceptionHandler(BindException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ExceptionPayload handleValidationError(BindException ex) {
    String errors =
        ex.getFieldErrors().stream()
            .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
            .collect(Collectors.joining(", "));

    return ExceptionPayload.builder()
        .code("400")
        .message(errors)
        .recommendation("Check your request")
        .traceId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now().toString())
        .build();
  }

  @ExceptionHandler({
    CategoryNotFoundException.class,
    ProductNotFoundException.class,
    UserNotFoundException.class
  })
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ExceptionPayload handleNotFoundError(Exception ex) {
    Map<String, String> errorMap =
        this.exceptionProperties.getErrors().get(ex.getClass().getSimpleName());

    return ExceptionPayload.builder()
        .code(errorMap.get(ConstantUtils.CODE))
        .message(errorMap.get(ConstantUtils.MESSAGE))
        .recommendation(errorMap.get(ConstantUtils.RECOMMENDATION))
        .traceId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now().toString())
        .build();
  }

  @ExceptionHandler({
    InvalidUsernameOrPasswordException.class,
    AccountCredentialsExpiredException.class,
    AccountExpiredException.class,
    AccountInactiveException.class,
    AccountLockedException.class,
    InvalidOrRevokedRefreshTokenException.class,
    RefreshTokenExpiredException.class
  })
  @ResponseStatus(HttpStatus.UNAUTHORIZED)
  public ExceptionPayload handleUnauthorizedError(Exception ex) {
    Map<String, String> errorMap =
        this.exceptionProperties.getErrors().get(ex.getClass().getSimpleName());

    return ExceptionPayload.builder()
        .code(errorMap.get(ConstantUtils.CODE))
        .message(errorMap.get(ConstantUtils.MESSAGE))
        .recommendation(errorMap.get(ConstantUtils.RECOMMENDATION))
        .traceId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now().toString())
        .build();
  }

  @ExceptionHandler({PasswordAndConfirmNotMatchException.class})
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ExceptionPayload handleBadRequestError(Exception ex) {
    Map<String, String> errorMap =
        this.exceptionProperties.getErrors().get(ex.getClass().getSimpleName());

    return ExceptionPayload.builder()
        .code(errorMap.get(ConstantUtils.CODE))
        .message(errorMap.get(ConstantUtils.MESSAGE))
        .recommendation(errorMap.get(ConstantUtils.RECOMMENDATION))
        .traceId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now().toString())
        .build();
  }

  @ExceptionHandler({EmailAlreadyExistException.class, UsernameAlreadyExistException.class})
  @ResponseStatus(HttpStatus.CONFLICT)
  public ExceptionPayload handleConflictError(Exception ex) {
    Map<String, String> errorMap =
        this.exceptionProperties.getErrors().get(ex.getClass().getSimpleName());

    return ExceptionPayload.builder()
        .code(errorMap.get(ConstantUtils.CODE))
        .message(errorMap.get(ConstantUtils.MESSAGE))
        .recommendation(errorMap.get(ConstantUtils.RECOMMENDATION))
        .traceId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now().toString())
        .build();
  }

  @ExceptionHandler({
    RefreshTokenTooManyAttemptsException.class,
    LoginTooManyAttemptsException.class
  })
  @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
  public ExceptionPayload handleTooManyRequestsError(Exception ex) {
    Map<String, String> errorMap =
        this.exceptionProperties.getErrors().get(ex.getClass().getSimpleName());

    return ExceptionPayload.builder()
        .code(errorMap.get(ConstantUtils.CODE))
        .message(errorMap.get(ConstantUtils.MESSAGE))
        .recommendation(errorMap.get(ConstantUtils.RECOMMENDATION))
        .traceId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now().toString())
        .build();
  }

  @ExceptionHandler({Exception.class})
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ExceptionPayload handleUnknowError(Exception ex) {
    Map<String, String> errorMap =
        this.exceptionProperties.getErrors().get(ConstantUtils.UNKNOWN_ERROR_EXCEPTION);

    return ExceptionPayload.builder()
        .code(errorMap.get(ConstantUtils.CODE))
        .message(errorMap.get(ConstantUtils.MESSAGE))
        .recommendation(errorMap.get(ConstantUtils.RECOMMENDATION))
        .traceId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now().toString())
        .build();
  }
}
