package shop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
class KeyCheck {
    KeyCheck(@Value("${OPENAI_API_KEY}") String key) {
        if (key.isBlank()) throw new IllegalStateException("OPENAI_API_KEY is empty");
    }
}
