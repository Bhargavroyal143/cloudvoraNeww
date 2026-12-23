package com.cloudvora;

import com.cloudvora.model.Status;
import com.cloudvora.model.Topic;
import com.cloudvora.data.CourseRepository;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CourseRepositoryTest {

    private final CourseRepository repo = new CourseRepository();

    @Test
    void hasSixteenTopicsEightLearnedEightComing() {
        assertEquals(16, repo.all().size());
        assertEquals(8, repo.count(Status.LEARNED));
        assertEquals(8, repo.count(Status.COMING));
    }

    @Test
    void idsAreUniqueAndEveryTopicHasAQuiz() {
        Set<String> ids = new HashSet<>();
        for (Topic t : repo.all()) {
            assertTrue(ids.add(t.id()), "duplicate id " + t.id());
            assertFalse(t.quiz().isEmpty(), "no quiz for " + t.id());
        }
    }

    @Test
    void searchFindsByKeywordAndStatus() {
        assertEquals("maven", repo.search("pom.xml", null).get(0).id());
        assertEquals(8, repo.search("", "COMING").size());
        assertTrue(repo.byId("nope").isEmpty());
    }
}
