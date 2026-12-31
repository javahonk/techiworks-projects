package shop;

import com.openai.errors.OpenAIException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AiErrors {
    private static final Logger log = LoggerFactory.getLogger(AiErrors.class);

    @ExceptionHandler
    ProblemDetail aiFailed(OpenAIException e) {
        log.warn("AI call failed: {}", e.getMessage());
        return ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE,
                "The assistant is not available. Please try again later.");
    }
}
