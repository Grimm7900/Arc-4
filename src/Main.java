import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonParseException;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Combatant> party;
        // Try loading an existing save file
        party = ReadFromJson("party.json");
        // If no save exists, create the starting party
        if (party == null) {
            // If a save file exists but could not be read, back it up first
            File saveFile = new File("party.json");
            if (saveFile.exists()) {
                File backup = new File("party.json.bak");
                backup.delete();
                saveFile.renameTo(backup);
                System.out.println("Unreadable save was backed up to party.json.bak");
            }
            party = createDefaultParty();
            System.out.println("Creating a new party...");
            saveToJson("party.json", party);
        }

        // Display character stats so the loaded data can be checked
        System.out.println("\n=== PARTY STATS ===");

        for (Combatant c : party) {
            System.out.println(c.toCsv());
        }

        // Display character attacks
        System.out.println("\n=== PARTY ATTACKS ===");

        for (Combatant c : party) {
            System.out.println(c.attack());
        }

        // Display special moves
        System.out.println("\n=== SPECIAL MOVES ===");

        for (Combatant c : party) {
            if (c instanceof Special) {
                Special s = (Special) c;
                System.out.println(s.useSpecialMove());
            }
        }

        // Change some data and save it again to prove saving and loading work
        // (this part can be deleted after testing)
        for (Combatant c : party) {
            if (c instanceof Necromancer) {
                Necromancer n = (Necromancer) c;
                n.summonMinion();
            } else if (c instanceof Archer) {
                Archer a = (Archer) c;
                a.useArrow();
            }
        }
        saveToJson("party.json", party);

        System.out.println("\nParty loaded successfully!");
    }

    // Create the starting party
    public static ArrayList<Combatant> createDefaultParty() {
        ArrayList<Combatant> party = new ArrayList<>();
        Warrior Jimmy = new Warrior("Jimmy", 100, 20, 20);
        Mage Timmy = new Mage("Timmy", 70, 20, 20);
        Archer Bob = new Archer("Bob", 100, 20, 20);
        Healer Richard = new Healer("Sarah", 80, 20, 30);
        Necromancer Joe = new Necromancer("Jack", 80, 20, 30, 2);
        Rogue Rick = new Rogue("Alex", 90, 20, 30);
        party.add(Jimmy);
        party.add(Timmy);
        party.add(Bob);
        party.add(Richard);
        party.add(Joe);
        party.add(Rick);
        return party;
    }

    // Save party as JSON
    public static void saveToJson(String filename, ArrayList<Combatant> party) {
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
        JsonArray array = new JsonArray();
        for (Combatant c : party) {
            JsonObject character = new JsonObject();
            // Store the character's class name
            character.addProperty("type", c.getClass().getSimpleName());
            // Store the character's data
            character.add("data", gson.toJsonTree(c));
            array.add(character);
        }

        try (FileWriter writer = new FileWriter(filename)) {
            gson.toJson(array, writer);
            System.out.println("Party successfully saved!");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // Load party from JSON
    public static ArrayList<Combatant> ReadFromJson(String filename) {
        File file = new File(filename);
        // Check whether a save file exists
        if (!file.exists()) {
            return null;
        }

        Gson gson = new Gson();
        ArrayList<Combatant> party = new ArrayList<>();
        try (FileReader reader = new FileReader(file)) {
            JsonElement root = JsonParser.parseReader(reader);
            // Check that the file holds a list (an empty file will fail this)
            if (!root.isJsonArray()) {
                System.out.println("Save file is empty or is not a valid party list.");
                return null;
            }
            JsonArray array = root.getAsJsonArray();
            for (JsonElement element : array) {
                // Skip anything that is not a character object
                if (!element.isJsonObject()) {
                    System.out.println("Skipping an invalid entry in the save file.");
                    continue;
                }
                JsonObject character = element.getAsJsonObject();
                // Skip characters that are missing their type or data
                if (!character.has("type") || !character.has("data") || !character.get("data").isJsonObject()) {
                    System.out.println("Skipping a character that is missing its type or data.");
                    continue;
                }
                String type = character.get("type").getAsString();
                JsonObject data = character.getAsJsonObject("data");
                Combatant c = null;
                // Rebuild the correct character class
                if (type.equals("Warrior")) {
                    c = gson.fromJson(data, Warrior.class);
                } else if (type.equals("Mage")) {
                    c = gson.fromJson(data, Mage.class);
                } else if (type.equals("Archer")) {
                    c = gson.fromJson(data, Archer.class);
                } else if (type.equals("Healer")) {
                    c = gson.fromJson(data, Healer.class);
                } else if (type.equals("Necromancer")) {
                    c = gson.fromJson(data, Necromancer.class);
                } else if (type.equals("Rogue")) {
                    c = gson.fromJson(data, Rogue.class);
                } else {
                    System.out.println("Unknown character type: " + type);
                }
                // Only add characters that loaded with valid information
                if (c != null && isValid(c)) {
                    party.add(c);
                } else if (c != null) {
                    System.out.println("Skipping invalid " + type + " in the save file.");
                }
            }
            // A save with no usable characters cannot be used
            if (party.isEmpty()) {
                System.out.println("Save file contained no usable characters.");
                return null;
            }
            return party;
        } catch (IOException | JsonParseException | IllegalStateException e) {
            System.out.println("Error reading save file: " + e.getMessage());
            return null;
        }
    }

    // Checks that a loaded character has a name, health, and level that make sense
    public static boolean isValid(Combatant c) {
        if (c.getName() == null || c.getName().trim().isEmpty()) {
            return false;
        }
        if (c.getHealth() < 0 || c.getLevel() < 1) {
            return false;
        }
        return true;
    }
}