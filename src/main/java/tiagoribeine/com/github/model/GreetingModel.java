package tiagoribeine.com.github.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class GreetingModel {
    private String message;
    private String timestamp;
    private String language;

    public GreetingModel(){
        this.timestamp = LocalDateTime.now().toString();
        this.language = "Portuguese";
    }


    public String getMessage() {
        return message;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getLanguage() {
        return language;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof GreetingModel that)) return false;
        return Objects.equals(getMessage(), that.getMessage()) && Objects.equals(getTimestamp(), that.getTimestamp()) && Objects.equals(getLanguage(), that.getLanguage());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getMessage(), getTimestamp(), getLanguage());
    }
}
