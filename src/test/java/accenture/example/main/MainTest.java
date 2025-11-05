package accenture.example.main;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import accenture.example.exercises.Level1;
import accenture.example.exercises.Level2;
import accenture.example.exercises.Level3;
import accenture.example.model.Person;
import accenture.example.util.Loader;

@SuppressWarnings("unchecked")
class MainTest {

    private final Main main = new Main();
    List<Person> people;

    @BeforeEach
    void setup() throws IOException {
        people = Loader.getInstance().loadFromJson("data.json", Person.class);
    }

    @Test
    void level1Test() throws Exception {

        Set<String> expectedNames = Set.of("John", "Emma", "Michael", "Sarah", "David", "Lisa", "James");

        try {
            Method method = Main.class.getDeclaredMethod("listNames", List.class);
            Collection<String> uniqueNames = (Collection<String>) method.invoke(main, people);

            assertEquals(7, uniqueNames.size());
            expectedNames.forEach(name -> assertTrue(uniqueNames.contains(name), "Should contain name: " + name));
        } catch (NoSuchMethodException e) {
            if (main instanceof Level1) {
                throw new AssertionError("Method listNamesWithCount(List<Person>) not found in Main class");
            }
            System.out.println("Skipping test as Main does not implement Level1");
        }
    }

    @Test
    void level2Test() throws Exception {

        try {
            Method method = Main.class.getDeclaredMethod("listNamesWithCount", List.class);
            Map<String, Integer> nameCounts = (Map<String, Integer>) method.invoke(main, people);

            assertEquals(7, nameCounts.size());
            assertEquals(3, nameCounts.get("John"));
            assertEquals(3, nameCounts.get("Emma"));
            assertEquals(3, nameCounts.get("Michael"));
            assertEquals(3, nameCounts.get("Sarah"));
            assertEquals(3, nameCounts.get("David"));
            assertEquals(3, nameCounts.get("Lisa"));
            assertEquals(2, nameCounts.get("James"));
        } catch (NoSuchMethodException e) {
            if (main instanceof Level2) {
                throw new AssertionError("Method listNamesWithCount(List<Person>) not found in Main class");
            }
            System.out.println("Skipping test as Main does not implement Level2");
        }
    }

    @Test
    void level3Test() throws Exception {

        try {
            Method method = Main.class.getDeclaredMethod("getOldestPerson", List.class);
            String oldestPerson = (String) method.invoke(main, people);

            assertEquals("David", oldestPerson);
        } catch (NoSuchMethodException e) {
            if (main instanceof Level3) {
                throw new AssertionError("Method getOldestPerson(List<Person>) not found in Main class");
            }
            System.out.println("Skipping test as Main does not implement Level3");
        }
    }
}