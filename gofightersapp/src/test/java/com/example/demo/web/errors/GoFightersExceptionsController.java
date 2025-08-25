package com.example.demo.web.errors;

import academyocean.herocombatgame.spring.web.errors.HeroNotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.TypeMismatchException;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;

// There are two types of tests that can be set up in here:

// One of them, the simpler sort is where we just have an endpoint that throws the exception
// back to be intercepted by the Global Exception Handler

// The other one, the more involved one, and perhaps the more worthwhile one is the one which sets up
// an endpoint to be used in a specific way which triggers the application to throw an exception
// to more closely simulate the real world use case error.

@RestController
public class GoFightersExceptionsController {

    @GetMapping("/test/concurrency-failure")
    public void concurrencyFailure() {
        throw new ConcurrencyFailureException("test concurrency failure");
    }

    @PostMapping("/test/method-argument")
    public void methodArgument(@Valid @RequestBody TestDTO testDTO) {
    }

    @GetMapping("/test/media-type-not-acceptable")
    public void mediaTypeNotAcceptable() throws HttpMediaTypeNotAcceptableException {
        throw new HttpMediaTypeNotAcceptableException("Provided Media Type Not Acceptable.");
    }

    @GetMapping("/test/max-upload-size-exceeded")
    public void maxUploadSizeExceeded() throws MaxUploadSizeExceededException {
        throw new MaxUploadSizeExceededException(128);
    }

    @PutMapping("/test/request-method-not-supported")
    public void methodNotSupportedPutMapping() throws HttpRequestMethodNotSupportedException {
        throw new HttpRequestMethodNotSupportedException("POST PUT PATCH DELETE");
    }

    @GetMapping("/test/http-message-not-readable")
    public void messageNotReadable() throws HttpMessageNotReadableException {
        final String testMessage = "Request Message";
        throw new HttpMessageNotReadableException(testMessage);
    }

    @GetMapping("/test/http-message-not-writable")
    public void messageNotWritable() throws HttpMessageNotWritableException {
        final String testMessage = "Request Message";
        throw new HttpMessageNotWritableException(testMessage);
    }

    @GetMapping("/test/hero-not-found-exception/{id}")
    public void heroNotFoundException(@PathVariable String heroId) {
        throw new HeroNotFoundException(heroId);
    }

    @GetMapping("/test/test-missing-path-variable")
    public void missingPathVariable(@PathVariable String testPathVar) {
    }

    @GetMapping("/test/test-missing-request-parameter")
    public void missingRequestParam(@RequestParam String testRequestParameter) {
    }

    @GetMapping("/test/missing-servlet-request-parameter")
    public void missingServletRequestParameter() throws MissingServletRequestParameterException {
        throw new MissingServletRequestParameterException("Test Param", "Test Type");

    }

    @GetMapping("/test/missing-servlet-request-part")
    public void missingServletRequestPart() throws MissingServletRequestPartException {
        throw new MissingServletRequestPartException("Test Request Part");
    }

    @GetMapping("/test/test-type-mismatch")
    public void testTypeMismatchException() {
        final String testString = "testString";
        throw new TypeMismatchException(testString, Integer.class);
    }

    @GetMapping("/test/internal-server-error")
    public void internalServerError() {
        throw new RuntimeException();
    }

    public static class TestDTO {

        @NotNull
        private String test;
    }
}


