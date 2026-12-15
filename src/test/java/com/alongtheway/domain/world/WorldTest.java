package com.alongtheway.domain.world;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class WorldTest {
    private World world;
    private Location square;
    private Location cafe;
    private Location outsideWorld;
    private Location entrance;

    @BeforeEach
    void setUp() {
        world = new World();

        square = new Location("village-square", "village square", List.of("town centre"));
        cafe = new Location("cafe", "café", List.of());
        outsideWorld = new Location("outside", "outside the village", List.of());
        entrance = new Location("entrance", "village entrance", List.of());
    }

    @Test
    void testLocations() {
        world.addLocation(null);
        world.addLocation(square);
        world.addLocation(square);
        world.addLocation(new Location("village-square", "another square", List.of()));

        Map<String, Location> locations = world.getLocations();

        assertEquals(1, locations.size());
        assertSame(square, locations.get("village-square"));
        assertSame(square, world.getLocationById("village-square"));
        assertNull(world.getLocationById("missing"));
    }

    @Test
    void testFindLocation() {
        world.addLocation(square);
        world.addLocation(cafe);

        assertSame(square, world.findLocation("VILLAGE SQUARE"));
        assertSame(square, world.findLocation("  TOWN-CENTRE! "));
        assertNull(world.findLocation("unknown"));
        assertNull(world.findLocation("!!!"));
        assertNull(world.findLocation(null));
    }

    @Test
    void testStartingLocation() {
        world.addLocation(entrance);
        world.setStartingLocation(entrance);
        assertSame(entrance, world.getStartingLocation());
    }

    @Test
    void testLinks() {
        square.addLink(Direction.EAST, cafe);
        world.addLocation(square);
        world.addLocation(cafe);

        List<Link> squareLinks = world.getLinks(square);

        assertEquals(1, squareLinks.size());
        assertSame(cafe, squareLinks.get(0).getDestination());
        assertEquals(squareLinks, square.getLinks());
        assertTrue(world.getLinks(null).isEmpty());
        assertTrue(world.getLinks(outsideWorld).isEmpty());
    }
}
