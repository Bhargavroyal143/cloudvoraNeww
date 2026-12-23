package com.cloudvora;

import com.cloudvora.model.Topic;
import com.cloudvora.data.CourseRepository;
import com.cloudvora.service.ProgressService;
import com.cloudvora.service.QuizService;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class QuizServiceTest {

    private final Topic maven = new CourseRepository().byId("maven").orElseThrow();
    private final QuizService quiz = new QuizService();

    @Test
    void allCorrectAnswersGiveFullScore() {
        int[] right = maven.quiz().stream().mapToInt(q -> q.answer()).toArray();
        Map<String, Object> r = quiz.check(maven, right);
        assertEquals(maven.quiz().size(), r.get("score"));
    }

    @Test
    void missingAnswersCountAsWrong() {
        assertEquals(0, quiz.check(maven, new int[0]).get("score"));
    }

    @Test
    void parseAnswersHandlesBadInput() {
        assertArrayEquals(new int[]{0, -1, 2}, QuizService.parseAnswers("0,x,2"));
        assertEquals(0, QuizService.parseAnswers(null).length);
    }

    @Test
    void progressToggleMarksAndUnmarks() {
        ProgressService p = new ProgressService();
        assertTrue(p.toggle("u1", "git"));
        assertTrue(p.completed("u1").contains("git"));
        assertFalse(p.toggle("u1", "git"));
        assertTrue(p.completed("u1").isEmpty());
    }

    @Test
    void quizSentToBrowserHasNoAnswers() {
        Map<String, Object> d = maven.toDetailMap();
        assertFalse(d.toString().contains("explain="));
        assertFalse(d.toString().contains("answer="));
    }
}
