package com.alongtheway.repository;

import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Direction;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class WorldRepositoryTest {

    private World world;
    private Location pickup;
    private Location crossroads;
    private Location forest;
    private Location rocks;
    private Location station;

    @BeforeEach
    void setUp() throws IOException {
        world = new WorldRepository("/com/alongtheway/fixture/world.json").load();
        pickup = world.getLocationById("pickup");
        crossroads = world.getLocationById("crossroads");
        forest = world.getLocationById("forest");
        rocks = world.getLocationById("rocks");
        station = world.getLocationById("station");
    }

    @Test
    void missingFileFails() {
        assertThrows(IOException.class, () -> new WorldRepository("/com/alongtheway/fixture/missing.json"));
    }

    @Test
    void loadsLocations() {
        assertEquals(Set.of("pickup", "crossroads", "forest", "rocks", "station"), world.getLocations().keySet());
        assertEquals("Pickup Point", pickup.getName());
        assertSame(station, world.findLocation("weather station"));
        assertSame(rocks, world.findLocation("stairs"));
    }

    @Test
    void loadsStartAndExit() {
        assertSame(pickup, world.getStartingLocation());
        assertTrue(pickup.isStart());
        assertFalse(pickup.isExit());
        assertTrue(station.isExit());
        assertFalse(crossroads.isStart());
        assertFalse(crossroads.isExit());
    }

    @Test
    void loadsCharacters() {
        Character daniel = pickup.findCharacter("van driver");

        assertNotNull(daniel);
        assertEquals("daniel", daniel.getCharacterId());
        assertEquals("Daniel", daniel.getName());
        assertSame(daniel, pickup.findCharacter("driver"));
        assertNotNull(crossroads.findCharacter("cafe owner"));
        assertNull(forest.findCharacter("daniel"));
    }

    @Test
    void loadsItems() {
        Item rope = pickup.findItem("coil");
        Item board = pickup.findItem("notice board");

        assertNotNull(rope);
        assertEquals("rope", rope.getItemId());
        assertEquals("Rope", rope.getName());
        assertFalse(rope.isFixed());
        assertTrue(board.isFixed());
        assertNull(crossroads.findItem("rope"));
    }

    @Test
    void linksBothWays() {
        assertSame(crossroads, pickup.getLink(Direction.NORTH));
        assertSame(pickup, crossroads.getLink(Direction.SOUTH));

        assertSame(forest, crossroads.getLink(Direction.NORTHWEST));
        assertSame(crossroads, forest.getLink(Direction.SOUTHEAST));

        assertSame(rocks, crossroads.getLink(Direction.NORTHEAST));
        assertSame(crossroads, rocks.getLink(Direction.SOUTHWEST));

        assertSame(station, forest.getLink(Direction.NORTHEAST));
        assertSame(forest, station.getLink(Direction.SOUTHWEST));

        assertSame(station, rocks.getLink(Direction.NORTHWEST));
        assertSame(rocks, station.getLink(Direction.SOUTHEAST));
    }

    @Test
    void ignoresBadLinks() {
        // station links to a missing location ("north") and uses a non-direction ("sideways")
        assertEquals(2, station.getLinks().size());
        assertTrue(station.hasLink(forest));
        assertTrue(station.hasLink(rocks));
        assertFalse(station.hasLink(pickup));
        assertNull(station.getLink(Direction.NORTH));
    }
}
