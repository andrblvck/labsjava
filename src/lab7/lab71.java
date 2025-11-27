package lab7;

import java.util.*;
import java.util.stream.*;

class User {
    private String name;
    private int age;
    private String city;
    private List<String> tags;

    public User(String name, int age, String city, List<String> tags) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.tags = tags;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCity() { return city; }
    public List<String> getTags() { return tags; }

    @Override
    public String toString() {
        return name + " (" + age + ", " + city + ", " + tags + ")";
    }
}

public class lab71 {
    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("Ваня", 14, "Москва", Arrays.asList("музыка", "спорт")),
                new User("Олег", 23, "Кишинёв", Arrays.asList("игры", "спорт")),
                new User("Виктор", 20, "Москва", Arrays.asList("путешествие", "музыка")),
                new User("Аня", 34, "Тирасполь", Arrays.asList("спорт", "путешествие")),
                new User("Катя", 12, "Москва", Arrays.asList("игры", "музыка")),
                new User("Соня", 44, "Кишинёв", Arrays.asList("путешествие")),
                new User("Тимур", 17, "Тирасполь", Arrays.asList("музыка", "cooking")),
                new User("Женя", 40, "Москва", Arrays.asList("игры")),
                new User("Денис", 22, "Кишинёв", Arrays.asList("спорт", "путешествие")),
                new User("Саша", 20, "Тирасполь", Arrays.asList("музыка", "игры")),
                new User("Маша", 9, "Москва", Arrays.asList("путешествие", "спорт")),
                new User("Таня", 26, "Кишинёв", Arrays.asList("cooking", "музыка")),
                new User("Лиза", 26, "Тирасполь", Arrays.asList("спорт", "путешествие")),
                new User("Петя", 12, "Москва", Arrays.asList("игры")),
                new User("Влад", 10, "Кишинёв", Arrays.asList("музыка", "спорт"))
        );

        System.out.println("Пользователи старше 18:");
        users.stream().filter(u -> u.getAge() > 18).forEach(System.out::println);

        System.out.println("\nПользователи из Москва:");
        users.stream().filter(u -> u.getCity().equals("Москва")).forEach(System.out::println);

        System.out.println("\nПользователи с тегом 'музыка':");
        users.stream().filter(u -> u.getTags().contains("музыка")).forEach(System.out::println);

        System.out.println("\nСортировка по возрасту:");
        users.stream().sorted(Comparator.comparingInt(User::getAge)).forEach(System.out::println);

        System.out.println("\nСортировка по имени:");
        users.stream().sorted(Comparator.comparing(User::getName)).forEach(System.out::println);

        System.out.println("\nСортировка по городу, затем по имени:");
        users.stream().sorted(Comparator.comparing(User::getCity).thenComparing(User::getName)).forEach(System.out::println);

        System.out.println("\nСписок имён пользователей:");
        List<String> names = users.stream().map(User::getName).collect(Collectors.toList());
        System.out.println(names);

        System.out.println("\nСписок длин имён:");
        List<Integer> nameLengths = users.stream().map(u -> u.getName().length()).collect(Collectors.toList());
        System.out.println(nameLengths);

        System.out.println("\nВсе уникальные теги:");
        List<String> uniqueTags = users.stream().flatMap(u -> u.getTags().stream()).distinct().collect(Collectors.toList());
        System.out.println(uniqueTags);

        System.out.println("\nГруппировка по городу:");
        Map<String, List<User>> byCity = users.stream().collect(Collectors.groupingBy(User::getCity));
        byCity.forEach((city, list) -> System.out.println(city + " -> " + list));

        System.out.println("\nГруппировка по возрастной категории:");
        Map<String, List<User>> byAgeCategory = users.stream().collect(Collectors.groupingBy(u -> {
            if (u.getAge() <= 12) return "child";
            else if (u.getAge() <= 17) return "teen";
            else return "adult";
        }));
        byAgeCategory.forEach((category, list) -> System.out.println(category + " -> " + list));

        System.out.println("\nСуммарный возраст всех пользователей:");
        int totalAge = users.stream().map(User::getAge).reduce(0, Integer::sum);
        System.out.println(totalAge);

        System.out.println("\nСредний возраст:");
        double averageAge = users.stream().mapToInt(User::getAge).average().orElse(0);
        System.out.println(averageAge);

        System.out.println("\nСамый старший пользователь:");
        users.stream().reduce((u1, u2) -> u1.getAge() >= u2.getAge() ? u1 : u2).ifPresent(System.out::println);

        System.out.println("\nСамый молодой пользователь:");
        users.stream().reduce((u1, u2) -> u1.getAge() <= u2.getAge() ? u1 : u2).ifPresent(System.out::println);
    }
}

