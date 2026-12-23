package com.cloudvora;

import com.cloudvora.web.Api;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Calls the same code api.jsp calls, without needing Tomcat. */
class ApiTest {

    private Api.Result call(String action, String id, String method) {
        return Api.handle(action, id, null, null, null, "test-user", method);
    }

    @Test
    void statsAndHealth() {
        assertTrue(call("stats", null, "GET").body().contains("\"topics\":16"));
        assertTrue(call("health", null, "GET").body().contains("UP"));
    }

    @Test
    void topicFoundAndNotFound() {
        assertEquals(200, call("topic", "maven", "GET").status());
        assertEquals(404, call("topic", "nope", "GET").status());
    }

    @Test
    void quizAndToggleNeedPost() {
        assertEquals(405, call("toggle", "git", "GET").status());
        Api.Result r = Api.handle("quiz", "git", null, null, "0,0", "test-user", "POST");
        assertEquals(200, r.status());
        assertTrue(r.body().contains("\"total\":2"));
    }

    @Test
    void toggleAddsProgress() {
        Api.Result r = Api.handle("toggle", "linux", null, null, null, "u-toggle", "POST");
        assertTrue(r.body().contains("\"count\":1"));
    }

    @Test
    void unknownActionIs400() {
        assertEquals(400, call("dance", null, "GET").status());
    }
}
