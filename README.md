# Arc 3 Project – RPG Battle Roster

## Project Overview

The Arc 3 Project is a Java-based RPG Battle Roster application. It manages a party of different character classes and demonstrates object-oriented programming, inheritance, polymorphism, interfaces, file handling, and JSON data storage.

The program saves the party's information to an external JSON file so that character data can be restored when the application is launched again.

## Technologies Used

- **Java** – Main programming language.
- **Gson** – External library used to convert Java objects into JSON and read JSON data back into Java objects.
- **JSON** – Structured format used to store the party's information.
- **IntelliJ IDEA** – Development environment.

## Character Classes

The party contains six different character classes:

| Character Class | Special Properties |
|---|---|
| Warrior | Defense |
| Mage | Mana |
| Archer | Arrows |
| Healer | Mana |
| Necromancer | Mana and Minions |
| Rogue | Energy |

Each character inherits from the abstract `Combatant` class, which provides shared properties such as name, health, and level.

The `Special` interface is implemented by classes that have a special move.

## How to Run the Program

### Requirements
- Java Runtime Environment (JRE) or Java Development Kit (JDK).
- The executable JAR file.
- Gson must be included in the executable JAR.

### Running from PowerShell or Command Prompt

1. Download or locate `Arc 3 Project.jar`.
2. Open PowerShell or Command Prompt.
3. Navigate to the folder containing the JAR file.
4. Run the following command:

`java -jar "Arc 3 Project.jar"`

The program will start and display the party's statistics, attacks, and available special moves.

## Saving and Loading Data

The program uses Gson to save and load character information in JSON format.

### Saving
- Each character is saved with its character type and data.
- Shared properties such as name, health, and level are stored.
- Character-specific properties such as mana, arrows, defense, energy, and minions are also stored.
- The program writes the party's information to `party.json`.

### Loading
- When the program starts, it checks for an existing `party.json` file.
- If the file exists and contains valid data, the program reconstructs the correct character objects.
- If no valid save exists, the program creates a default party.

### Backup and Recovery
The program uses `party.json.bak` as a backup of the previous save.

If a save file is invalid or corrupted, the program reports the problem and preserves a backup when possible.

## Error Handling

The program checks for:
- Missing save files.
- Invalid JSON formatting.
- Unknown character types.
- Missing character properties.
- Invalid character statistics.
- File reading and writing errors.

Error messages are displayed to help identify problems without silently accepting invalid character data.

## Project Structure

The project contains the following main Java files:

- `Main.java` – Starts the application and handles saving, loading, and party management.
- `Combatant.java` – Abstract parent class for all characters.
- `Warrior.java` – Warrior character class.
- `Mage.java` – Mage character class.
- `Archer.java` – Archer character class.
- `Healer.java` – Healer character class.
- `Necromancer.java` – Necromancer character class.
- `Rogue.java` – Rogue character class.
- `Special.java` – Interface for special character abilities.

## Save Files

The application creates and uses these files:

| File | Purpose |
|---|---|
| `party.json` | Stores the current party data. |
| `party.json.bak` | Backup of the previous save. |
| `party.json.tmp` | Temporary file used during saving. |

Keep these files in the same working directory as the application when running it.

## Testing

The application should be tested by:

1. Launching the executable JAR.
2. Confirming that all six character classes load correctly.
3. Checking that character statistics and resources are displayed.
4. Saving the party.
5. Closing and restarting the application.
6. Confirming that previously saved character information is restored.
7. Testing missing and corrupted save files.
8. Running the JAR outside the IntelliJ development environment.

## Conclusion

This project demonstrates object-oriented programming, inheritance, abstraction, polymorphism, interfaces, external library integration, JSON serialization, file handling, and application deployment.

The goal is to maintain and restore the complete RPG party state through external save files while handling invalid or missing data safely.
