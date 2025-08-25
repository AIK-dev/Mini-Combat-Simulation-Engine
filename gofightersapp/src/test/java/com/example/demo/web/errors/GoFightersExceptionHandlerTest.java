package com.example.demo.web.errors;

import academyocean.herocombatgame.spring.GoFightersSpringApplication;
import academyocean.herocombatgame.spring.service.HeroService;
import academyocean.herocombatgame.spring.web.errors.GoFightersErrorConstants;
import academyocean.herocombatgame.spring.web.errors.GoFightersGlobalExceptionHandler;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest(classes = {GoFightersSpringApplication.class, GoFightersExceptionsController.class, WebTestConfig.class, GoFightersGlobalExceptionHandler.class})
public class GoFightersExceptionHandlerTest {
    @Autowired
    private GoFightersExceptionsController controller;

    @Autowired
    private HeroService heroService;

    @Autowired
    private GoFightersGlobalExceptionHandler exceptionHandler;

    private MockMvc mockMvc;

    private List<String> emptyErrorList = new ArrayList<>();

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(exceptionHandler)
                .build();
    }

    @AfterEach
    public void afterEach() {
        heroService.deleteAllHeroes();
    }

    @Test
    public void testMethodArgumentNotValid() throws Exception {
        mockMvc.perform(post("/test/method-argument").content("{}").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    public void testHttpMediaTypeNotAcceptableException() throws Exception {
        final String expectedMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE +
                        GoFightersErrorConstants.MEDIA_TYPE_NOT_ACCEPTABLE;

        mockMvc.perform(get("/test/media-type-not-acceptable"))
                .andExpect(status().isNotAcceptable())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message")
                        .value(expectedMessage));
    }

    @Test
    public void testMaxUploadSizeExceeded() throws Exception {
        final String expectedMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE +
                GoFightersErrorConstants.MAX_UPLOAD_SIZE_EXCEEDED;

        mockMvc.perform(get("/test/max-upload-size-exceeded"))
                .andExpect(status().isPayloadTooLarge())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message")
                        .value(expectedMessage));
    }

    @Test
    public void testRequestMethodNotSupported() throws Exception {
        final String expectedMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE +
                "POST method is not supported for this request. Supported methods are PUT ";

        mockMvc.perform(post("/test/request-method-not-supported"))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message")
                        .value(expectedMessage));
    }

    @Test
    public void testHttpMessageNotReadable() throws Exception {
        final String expectedMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE +
                GoFightersErrorConstants.HTTP_MESSAGE_NOT_READABLE;

        final String expectedStatusCode = "INTERNAL_SERVER_ERROR";

        mockMvc.perform(get("/test/http-message-not-readable"))
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message")
                        .value(expectedMessage))
                .andExpect(MockMvcResultMatchers.jsonPath("$.httpStatusCode")
                        .value(expectedStatusCode))
                .andExpect(MockMvcResultMatchers.jsonPath("$.errors")
                        .value(emptyErrorList));

    }

    @Test
    public void testHttpMessageNotWritable() throws Exception {
        final String expectedMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE +
                GoFightersErrorConstants.HTTP_MESSAGE_NOT_WRITABLE;

        final String expectedStatusCode = "INTERNAL_SERVER_ERROR";

        mockMvc.perform(get("/test/http-message-not-writable"))
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError())
                .andExpect(MockMvcResultMatchers.jsonPath("$.message")
                        .value(expectedMessage))
                .andExpect(MockMvcResultMatchers.jsonPath("$.httpStatusCode")
                        .value(expectedStatusCode))
                .andExpect(MockMvcResultMatchers.jsonPath("$.errors")
                        .value(emptyErrorList));
    }

    @Test
    public void testMissingPathVariable() throws Exception {
        final String expectedMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE +
                "Required path variable 'testPathVar' of type String is missing from request URI.";

        final String expectedStatusCode = "INTERNAL_SERVER_ERROR";

        mockMvc.perform(get("/test/test-missing-path-variable"))
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message")
                        .value(expectedMessage))
                .andExpect(MockMvcResultMatchers.jsonPath("$.httpStatusCode")
                        .value(expectedStatusCode))
                .andExpect(MockMvcResultMatchers.jsonPath("$.errors")
                        .value(emptyErrorList));
    }

    @Test
    public void testMissingServletRequestPartException() throws Exception {
        final String requestPart = "Test Request Part";

        final String expectedMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE +
                "Request part " + requestPart + " is missing.";

        final String expectedStatusCode = "BAD_REQUEST";

        mockMvc.perform(get("/test/missing-servlet-request-part"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value(expectedMessage))
                .andExpect(MockMvcResultMatchers.jsonPath("$.httpStatusCode")
                        .value(expectedStatusCode))
                .andExpect(MockMvcResultMatchers.jsonPath("$.errors")
                        .value(emptyErrorList));
    }

    @Test
    public void testMissingServletRequestParameterException() throws Exception {
        final String testParam = "Test Param";
        final String testType = "Test Type";

        final String expectedMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE +
                "Request parameter " + testParam + " of type " + testType +
                " is missing.";

        final String expectedStatusCode = "BAD_REQUEST";

        mockMvc.perform(get("/test/missing-servlet-request-parameter"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value(expectedMessage))
                .andExpect(MockMvcResultMatchers.jsonPath("$.httpStatusCode")
                        .value(expectedStatusCode))
                .andExpect(MockMvcResultMatchers.jsonPath("$.errors")
                        .value(emptyErrorList));
    }

    @Test
    public void testTypeMismatchException() throws Exception {
        final String testString = "testString";
        final String expectedMessage = GoFightersErrorConstants.GO_FIGHTERS_EXCEPTION_MESSAGE +
                testString + " value of type " + testString.getClass().getSimpleName()+
                " should be of type " + Integer.class.getSimpleName();

        final String expectedStatusCode = "BAD_REQUEST";

        mockMvc.perform(get("/test/test-type-mismatch"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value(expectedMessage))
                .andExpect(MockMvcResultMatchers.jsonPath("$.httpStatusCode")
                        .value(expectedStatusCode))
                .andExpect(MockMvcResultMatchers.jsonPath("$.errors")
                        .value(emptyErrorList));
    }
}
