package com.cloudvora.service;

import com.cloudvora.model.Question;
import com.cloudvora.model.Topic;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class QuizService {

    /** answers[i] = option index chosen for question i (-1 = not answered). */
    public Map<String, Object> check(Topic topic, int[] answers) {
        List<Question> qs = topic.quiz();
        int score = 0;
        List<Map<String, Object>> results = new ArrayList<>();
        for (int i = 0; i < qs.size(); i++) {
            Question q = qs.get(i);
            int chosen = i < answers.length ? answers[i] : -1;
            boolean ok = chosen == q.answer();
            if (ok) score++;
            Map<String, Object> r = new LinkedHashMap<>();
            r.put("chosen", chosen);
            r.put("correct", q.answer());
            r.put("ok", ok);
            r.put("explain", q.explain());
            results.add(r);
        }
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("score", score);
        out.put("total", qs.size());
        out.put("results", results);
        return out;
    }

    public static int[] parseAnswers(String raw) {
        if (raw == null || raw.isBlank()) return new int[0];
        String[] parts = raw.split(",");
        int[] a = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            try {
                a[i] = Integer.parseInt(parts[i].trim());
            } catch (NumberFormatException e) {
                a[i] = -1;
            }
        }
        return a;
    }
}
