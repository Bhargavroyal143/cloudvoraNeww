package com.cloudvora.service;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Keeps each learner's completed topics, keyed by a random browser id (cookie).
 * In-memory for simplicity: restart = fresh. Swap for a database later (good next step!).
 */
public final class ProgressService {

    private final Map<String, Set<String>> done = new ConcurrentHashMap<>();
    private final Map<String, Integer> bestScore = new ConcurrentHashMap<>();

    public boolean toggle(String user, String topicId) {
        Set<String> set = done.computeIfAbsent(user, u -> ConcurrentHashMap.newKeySet());
        if (set.remove(topicId)) {
            return false;
        }
        set.add(topicId);
        return true;
    }

    public Set<String> completed(String user) {
        return Collections.unmodifiableSet(done.getOrDefault(user, Set.of()));
    }

    public void recordScore(String user, String topicId, int score) {
        bestScore.merge(user + "|" + topicId, score, Math::max);
    }

    public int bestScore(String user, String topicId) {
        return bestScore.getOrDefault(user + "|" + topicId, -1);
    }

    public int totalCompleted() {
        return done.values().stream().mapToInt(Set::size).sum();
    }
}
