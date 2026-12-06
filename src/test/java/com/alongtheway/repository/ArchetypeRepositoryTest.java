package com.alongtheway.repository;

import com.alongtheway.config.enums.AssessmentDimension;
import com.alongtheway.domain.assessment.Archetype;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        Map<AssessmentDimension, Double> barometer = archetypes.get(0).getWeights();

        assertEquals(
            List.of(
                AssessmentDimension.CURIOSITY,
                AssessmentDimension.CAUTION,
                AssessmentDimension.INDEPENDENCE
            ),
            List.copyOf(barometer.keySet())
        );
        assertEquals(5.0, barometer.get(AssessmentDimension.CURIOSITY));
        assertEquals(4.0, barometer.get(AssessmentDimension.CAUTION));
        assertEquals(
            Map.of(
                AssessmentDimension.INDEPENDENCE, 5.0,
                AssessmentDimension.OPENNESS, 4.0,
                AssessmentDimension.ASSERTIVENESS, 4.0
            ),
            archetypes.get(1).getWeights()
        );
    }
}
