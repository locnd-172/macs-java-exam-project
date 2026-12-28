package com.alongtheway.repository;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.alongtheway.config.enums.AssessmentDimension;
import com.alongtheway.domain.assessment.Archetype;

class ArchetypeRepositoryTest {

    private List<Archetype> archetypes;

    @BeforeEach
    void setUp() throws IOException {
        archetypes = new ArchetypeRepository("/com/alongtheway/fixture/archetypes.json").load();
    }

    @Test
    void missingFileFails() {
        assertThrows(IOException.class, () -> new ArchetypeRepository("/com/alongtheway/fixture/missing.json"));
    }

    @Test
    void loadsArchetypes() {
        assertEquals(2, archetypes.size());
        assertEquals("The Barometer", archetypes.get(0).getName());
        assertEquals(
            "You sense the pressure change before the storm arrives.",
            archetypes.get(0).getDescription()
        );
        assertEquals("The Kite", archetypes.get(1).getName());
    }

    @Test
    void loadsWeights() {
        Map<AssessmentDimension, Double> scores = Map.of(
            AssessmentDimension.CURIOSITY, 100.0,
            AssessmentDimension.CAUTION, 10.0,
            AssessmentDimension.INDEPENDENCE, 1.0,
            AssessmentDimension.OPENNESS, 100.0,
            AssessmentDimension.ASSERTIVENESS, 10.0
        );

        // curiosity 5, caution 4, independence 4
        double weight0 = (5 * 100 + 4 * 10 + 4 * 1) / 13.0;
        assertEquals(weight0, archetypes.get(0).match(scores), 0.001);
        
        // independence 5, openness 4, assertiveness 4
        double weight1 = (5 * 1 + 4 * 100 + 4 * 10) / 13.0;
        assertEquals(weight1, archetypes.get(1).match(scores), 0.001);
    }
}
