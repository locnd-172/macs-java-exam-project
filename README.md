# Somewhere Along the Way

## Game Overview

A console-based text adventure.

- **Story:** Looking for a break, you book an "escape from daily life" tour and arrive at a highland village, climbing mountain trails toward a summit.
- **Gameplay:** Explore places, interact with people, and find a way forward.
- **Assessment:** At the end, you'll see reflections and an archetype based on your choices along the way.

### How to Play

- Start from `new game`, enter your name, and play with commands.
- Check your surroundings for clues and use what you find to continue your journey.
- Commands:
```
look, look around
examine <thing or person>
go <direction>, go to <place>
take <item>
drop <item>
use <item>
inventory
talk to <person>
help <person>
help (show commands)
quit, exit
```

## Project Structure

```text
AlongTheWay/
├── docs/
│   ├── javadoc/
│   └── report/
├── src/
│   ├── main/
│   │   ├── java/com/alongtheway/
│   │   │   ├── action/
│   │   │   ├── config/
│   │   │   ├── domain/
│   │   │   ├── parser/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── util/
│   │   │   ├── GameConsole.java
│   │   │   └── Main.java
│   │   └── resources/narrative/
│   │       ├── archetypes.json
│   │       ├── journals.json
│   │       ├── observations.json
│   │       └── world.json
│   └── test/java/com/alongtheway/
└── pom.xml
```

## Authors

- Dang Loc Nguyen (`Dang.Loc.Nguyen@vub.be`)
- Sufian Ahmad (`Sufian.Ahmad@vub.be`)
