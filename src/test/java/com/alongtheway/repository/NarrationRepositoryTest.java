package com.alongtheway.repository;

import com.alongtheway.domain.narrative.NarrativeContent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class NarrationRepositoryTest {

    private NarrativeContent content;

    @BeforeEach
    void setUp() throws IOException {
        content = new NarrationRepository().load();
    }

    @Test
    void loadsNarration() {
        assertNotNull(content);
    }
}
