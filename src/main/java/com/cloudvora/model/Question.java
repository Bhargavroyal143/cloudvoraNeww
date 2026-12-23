package com.cloudvora.model;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public record Question(String text, List<String> options, int answer, String explain) {

    public Question {
        if (answer < 0 || answer >= options.size()) {
            throw new IllegalArgumentException("answer index out of range for: " + text);
        }
    }

    /** What the browser sees before answering: no answer, no explanation. */
    public Map<String, Object> toPublicMap() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("text", text);
        m.put("options", options);
        return m;
    }
}
