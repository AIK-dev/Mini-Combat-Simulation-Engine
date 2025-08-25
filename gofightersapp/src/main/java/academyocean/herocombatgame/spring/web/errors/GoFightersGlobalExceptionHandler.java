package academyocean.herocombatgame.spring.web.errors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.ConversionNotSupportedException;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.validation.method.MethodValidationException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestControllerAdvice
public class GoFightersGlobalExceptionHandler {

    protected final Log logger = LogFactory.getLog(getClass());

    // Introduce custom exception handling for some of the most commonly encountered errors that occur
    // when working with the Go Fighters API:


    // Status: Bad Request
    // Status Code: 400
    @ExceptionHandler({ MissingPathVariableException.class })
    protected UnifiedErrorResponse handleMissingPathVariable(
            MissingPathVariableException ex) {
        final String error = "Required path variable '" + ex.getVariableName() +
                "' of type " + ex.getParameter().getNestedParameterType().getSimpleName() +
                " is missing from request URI.";

        return handle(ex, ex.getStatusCode(), error);
    }

    @ExceptionHandler({ MissingServletRequestParameterException.class})
    protected UnifiedErrorResponse handleMissingServletRequestParameter(
            MissingServletRequestParameterException exception) {
        final String error = "Request parameter " + exception.getParameterName() + " of type " +
                exception.getParameterType() + " is missing.";

        return handle(exception, exception.getStatusCode(), error);
    }

    @ExceptionHandler({ MissingServletRequestPartException.class})
    protected UnifiedErrorResponse handleMissingServletRequestPart(
            MissingServletRequestPartException exception) {
        final String error = "Request part " + exception.getRequestPartName() +
                " is missing.";

        return handle(exception, exception.getStatusCode(), error);
    }

    @ExceptionHandler({ TypeMismatchException.class })
    protected UnifiedErrorResponse handleTypeMismatch(
            TypeMismatchException ex) {
        final String error = ex.getValue() + " value of type " +
                Objects.requireNonNull(ex.getValue()).getClass().getSimpleName() +
                " should be of type " +
                Objects.requireNonNull(ex.getRequiredType()).getSimpleName();

        return handle(ex, HttpStatus.BAD_REQUEST, error);
    }

    // Status: Not Found
    // Status Code: 404
    @ExceptionHandler({ NoHandlerFoundException.class })
    protected UnifiedErrorResponse handleNoHandlerFoundException(final NoHandlerFoundException exception) {
        final String noHandlerFoundMessage = "No handler found for " + exception.getHttpMethod() + " " + exception.getRequestURL();

        return handle(exception, exception.getStatusCode(), noHandlerFoundMessage);
    }

    // Status: Method Not Supported
    // Status Code: 405

    // Test this with PUT operation to endpoint:
    // http://localhost:8080/api/v1/heroes

    // Reference link:
    // https://www.baeldung.com/spring-request-method-not-supported-405
    @ExceptionHandler({ HttpRequestMethodNotSupportedException.class })
    protected UnifiedErrorResponse handleHttpRequestMethodNotSupported(
            HttpRequestMethodNotSupportedException exception) {
        final StringBuilder messageBuilder = new StringBuilder();

        messageBuilder.append(exception.getMethod());
        messageBuilder.append(" method is not supported for this request. Supported methods are ");
        Objects.requireNonNull(exception.getSupportedHttpMethods()).forEach(t -> messageBuilder.append(t).append(" "));

        return handle(exception, exception.getStatusCode(), messageBuilder.toString());
    }

    // Status: Not Acceptable
    // Status Code: 406
    @ExceptionHandler({ HttpMediaTypeNotAcceptableException.class })
    protected UnifiedErrorResponse handleMediaTypeNotAcceptable(final HttpMediaTypeNotAcceptableException exception) {

        return handle(exception, exception.getStatusCode(), GoFightersErrorConstants.MEDIA_TYPE_NOT_ACCEPTABLE);
    }

    // Status: Request Entity Too Large
    // Status Code: 413
    @ExceptionHandler({ MaxUploadSizeExceededException.class })
    protected UnifiedErrorResponse handleMaxUploadSizeExceededException(
            MaxUploadSizeExceededException ex) {

        return handle(ex, ex.getStatusCode(), GoFightersErrorConstants.MAX_UPLOAD_SIZE_EXCEEDED);
    }

    // Status: Unsupported Media Type
    // Status Code: 415

    // Test this by executing a POST with an application/xml request body to API endpoint:
    // http://localhost:8080/api/v1/heroes
    @ExceptionHandler({ HttpMediaTypeNotSupportedException.class })
    protected UnifiedErrorResponse handleHttpMediaTypeNotSupported(
            HttpMediaTypeNotSupportedException ex) {
        final StringBuilder messageBuilder = new StringBuilder();

        messageBuilder.append(ex.getContentType());
        messageBuilder.append(" media type is not supported. Supported media types are ");
        ex.getSupportedMediaTypes().forEach(type -> messageBuilder.append(type).append(" "));

        return handle(ex, ex.getStatusCode(), messageBuilder.toString());
    }

    // Status: Internal Server Error
    // Status Code: 500

    // Test this with POST with empty request body to API endpoint:
    // http://localhost:8080/api/v1/heroes
    @ExceptionHandler(HttpMessageNotReadableException.class)
    protected UnifiedErrorResponse handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex) {

        return handle(ex, HttpStatus.INTERNAL_SERVER_ERROR, GoFightersErrorConstants.HTTP_MESSAGE_NOT_READABLE);
    }

    @ExceptionHandler({ ConversionNotSupportedException.class })
    protected UnifiedErrorResponse handleConversionNotSupported(
            ConversionNotSupportedException ex) {

        return handle(ex, HttpStatus.INTERNAL_SERVER_ERROR, GoFightersErrorConstants.CONVERSION_NOT_SUPPORTED);
    }

    @ExceptionHandler({ HttpMessageNotWritableException.class })
    protected UnifiedErrorResponse handleHttpMessageNotWritable(
            HttpMessageNotWritableException ex) {

        return handle(ex, HttpStatus.INTERNAL_SERVER_ERROR, GoFightersErrorConstants.HTTP_MESSAGE_NOT_WRITABLE);
    }

    @ExceptionHandler({ MethodValidationException.class })
    protected UnifiedErrorResponse handleMethodValidationException(
            MethodValidationException exception) {

        return handle(exception, HttpStatus.INTERNAL_SERVER_ERROR, GoFightersErrorConstants.METHOD_VALIDATION_FAILED);
    }

    @ExceptionHandler({ MethodArgumentNotValidException.class })
    protected UnifiedErrorResponse handleMethodArgumentNotValid(
            MethodArgumentNotValidException exception) {

        logger.info(exception.getClass().getName());

        final List<String> errorList = new ArrayList<>();
        for (final FieldError error : exception.getBindingResult().getFieldErrors()) {
            errorList.add(error.getField() + ": " + error.getDefaultMessage());
        }
        for (final ObjectError error : exception.getBindingResult().getGlobalErrors()) {
            errorList.add(error.getObjectName() + ": " + error.getDefaultMessage());
        }

        return handleErrorList(exception, exception.getStatusCode(), GoFightersErrorConstants.METHOD_ARGUMENT_NOT_VALID, errorList);
    }

    // Custom Go Fighters Exceptions
    @ExceptionHandler({ HeroIsDeletedException.class})
    public UnifiedErrorResponse handleHeroIsDeletedException(final HeroIsDeletedException exception) {
        return handle(exception, HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    @ExceptionHandler({ HeroNotFoundException.class})
    public UnifiedErrorResponse handleHeroNotFoundException(final HeroNotFoundException exception) {

        return handle(exception, HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage());
    }

    // Default handler to catch Internal Server Errors
    @ExceptionHandler({ Exception.class })
    public UnifiedErrorResponse handleAll(final Exception exception) {

        return handle(exception, HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage());
    }

    private UnifiedErrorResponse handle(final Exception ex, final HttpStatusCode httpCode, final String message) {
        final String exceptionMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE + message;

        logger.error(exceptionMessage);
        printStackTrace(ex);

        final GoFightersApiError apiError = new GoFightersApiError(httpCode, exceptionMessage);
        return new UnifiedErrorResponse(apiError, httpCode);
    }

    private UnifiedErrorResponse handleErrorList(final Exception ex, final HttpStatusCode httpCode, final String message, List<String> errors) {
        final String exceptionMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE + message;

        logger.error(exceptionMessage);
        printStackTrace(ex);

        final GoFightersApiError apiError = new GoFightersApiError(httpCode, exceptionMessage, errors);
        return new UnifiedErrorResponse(apiError, httpCode);
    }

    private void printStackTrace(Exception ex) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        ex.printStackTrace(printWriter);
        logger.error(stringWriter.toString());
    }
}


