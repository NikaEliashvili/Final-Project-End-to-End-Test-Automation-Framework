package framework.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonAnySetter;

import java.util.HashMap;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiResponse {
    private Object responseCode;
    private String message;

    // Optional: keep extra fields if you ever want them (products, user, etc.)
    private final Map<String, Object> extra = new HashMap<>();

    public Object getResponseCode() { return responseCode; }
    public void setResponseCode(Object responseCode) { this.responseCode = responseCode; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public int responseCodeAsInt() {
        if (responseCode == null) return -1;
        if (responseCode instanceof Integer) return (Integer) responseCode;
        return Integer.parseInt(responseCode.toString().trim());
    }

    public Map<String, Object> getExtra() { return extra; }

    @JsonAnySetter
    public void putExtra(String key, Object value) {
        extra.put(key, value);
    }
}
