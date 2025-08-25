package academyocean.herocombatgame.spring.web.errors;

public final class GoFightersErrorConstants {
    public static final String GO_FIGHTERS_EXCEPTION_MESSAGE = "Go Fighters Server Exception: ";

    public static final String MEDIA_TYPE_NOT_ACCEPTABLE = "Provided media type is not acceptable.";
    public static final String MAX_UPLOAD_SIZE_EXCEEDED = "Maximum upload size exceeded.";
    public static final String HTTP_MESSAGE_NOT_READABLE = "HTTP Message is not readable.";
    public static final String HTTP_MESSAGE_NOT_WRITABLE = "HTTP Message is not writable.";
    public static final String CONVERSION_NOT_SUPPORTED = "Required conversion was not supported.";
    public static final String METHOD_VALIDATION_FAILED = "Validation for the provided HTTP method failed.";
    public static final String METHOD_ARGUMENT_NOT_VALID = "Method Argument for the attempted operation was not valid.";

    private GoFightersErrorConstants() {
    }
}