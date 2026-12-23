package com.cloudvora.model;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public record Topic(int order, String id, String name, String tagline, String color, String icon,
                    Status status, String eli10, String realLife, String cloudvora,
                    List<String> keywords, String commands, List<Question> quiz) {

    public Map<String, Object> toSummaryMap() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("order", order);
        m.put("id", id);
        m.put("name", name);
        m.put("tagline", tagline);
        m.put("color", color);
        m.put("icon", icon);
        m.put("status", status.name());
        m.put("keywords", keywords);
        return m;
    }

    public Map<String, Object> toDetailMap() {
        Map<String, Object> m = toSummaryMap();
        m.put("eli10", eli10);
        m.put("realLife", realLife);
        m.put("cloudvora", cloudvora);
        m.put("commands", commands);
        m.put("quiz", quiz.stream().map(Question::toPublicMap).toList());
        return m;
    }
}
