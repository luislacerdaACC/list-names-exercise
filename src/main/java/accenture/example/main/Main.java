package accenture.example.main;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import accenture.example.exercises.Level1;
import accenture.example.exercises.Level2;
import accenture.example.exercises.Level3;
import accenture.example.model.Person;

public class Main implements Level1, Level2, Level3 {

    @Override
    public Collection<String> listNames(List<Person> people) {
        return people.stream()
                .map(Person::getName)
                .collect(Collectors.toSet());
    }

    @Override
    public Map<String, Integer> listNamesWithCount(List<Person> people) {
        return people.stream()
                .map(Person::getName)
                .collect(Collectors.groupingBy((name -> name),
                        Collectors.summingInt(name -> 1)));
    }

    @Override
    public String getOldestPerson(List<Person> people) {
        return people.stream()
                .max((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()))
                .map(Person::getName)
                .orElse(null);
    }
}
