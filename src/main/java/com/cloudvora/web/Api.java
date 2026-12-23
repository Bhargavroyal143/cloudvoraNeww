package com.cloudvora.web;

import com.cloudvora.data.CourseRepository;
import com.cloudvora.model.Status;
import com.cloudvora.model.Topic;
import com.cloudvora.service.ProgressService;
import com.cloudvora.service.QuizService;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * All API logic in plain Java (no Spring, no servlet library needed).
 * api.jsp passes the request values here and prints the JSON we return.
 *
 *   GET  api.jsp?action=stats
 *   GET  api.jsp?action=topics&q=&status=LEARNED|COMING
 *   GET  api.jsp?action=topic&id=maven
 *   POST api.jsp?action=quiz&id=maven&answers=0,2
 *   GET  api.jsp?action=progress
 *   POST api.jsp?action=toggle&id=maven
 */
public final class Api {

    /** HTTP status + JSON body. (A plain class, so every Tomcat JSP compiler reads it easily.) */
    public static final class Result {
        private final int status;
        private final String body;

        public Result(int status, String body) {
            this.status = status;
            this.body = body;
        }

        public int status() { return status; }

        public String body() { return body; }
    }

    private static final CourseRepository REPO = new CourseRepository();
    private static final ProgressService PROGRESS = new ProgressService();
    private static final QuizService QUIZ = new QuizService();

    private Api() { }

    public static Result handle(String action, String id, String q, String status,
                                String answers, String user, String method) {
        try {
            String a = action == null ? "" : action;
            boolean post = "POST".equalsIgnoreCase(method);
            switch (a) {
                case "stats":
                    return ok(stats());
                case "topics":
                    return ok(REPO.search(q, status).stream().map(Topic::toSummaryMap).toList());
                case "topic": {
                    Optional<Topic> t = REPO.byId(id);
                    if (t.isEmpty()) return error(404, "Topic not found");
                    Map<String, Object> m = t.get().toDetailMap();
                    m.put("completed", PROGRESS.completed(user).contains(id));
                    m.put("bestScore", PROGRESS.bestScore(user, id));
                    return ok(m);
                }
                case "quiz": {
                    if (!post) return error(405, "Use POST");
                    Optional<Topic> t = REPO.byId(id);
                    if (t.isEmpty()) return error(404, "Topic not found");
                    Map<String, Object> r = QUIZ.check(t.get(), QuizService.parseAnswers(answers));
                    PROGRESS.recordScore(user, id, (Integer) r.get("score"));
                    return ok(r);
                }
                case "progress":
                    return ok(progress(user));
                case "toggle":
                    if (!post) return error(405, "Use POST");
                    if (REPO.byId(id).isEmpty()) return error(404, "Topic not found");
                    PROGRESS.toggle(user, id);
                    return ok(progress(user));
                case "health":
                    return ok(Map.of("status", "UP"));
                default:
                    return error(400, "Unknown action");
            }
        } catch (RuntimeException e) {
            return error(500, "Something went wrong");
        }
    }

    private static Map<String, Object> stats() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("days", 90);
        m.put("currentDay", 37);
        m.put("topics", REPO.all().size());
        m.put("learned", REPO.count(Status.LEARNED));
        m.put("coming", REPO.count(Status.COMING));
        return m;
    }

    private static Map<String, Object> progress(String user) {
        var done = PROGRESS.completed(user);
        Map<String, Object> m = new LinkedHashMap<>();
        List<String> list = done.stream().sorted().toList();
        m.put("completed", list);
        m.put("count", done.size());
        m.put("percent", Math.round(done.size() * 100.0 / REPO.all().size()));
        return m;
    }

    private static Result ok(Object body) {
        return new Result(200, Json.write(body));
    }

    private static Result error(int code, String msg) {
        return new Result(code, Json.write(Map.of("error", msg)));
    }
}
