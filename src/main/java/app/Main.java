package app;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();
        InputStream is = Main.class.getClassLoader().getResourceAsStream("books.json");
        if (is == null) {
            System.out.println("books.json не найден!");
            return;
        }
        List<Visitor> visitors = gson.fromJson(
                new InputStreamReader(is, StandardCharsets.UTF_8),
                new TypeToken<List<Visitor>>() {}.getType());

        // Trim всех строк — в JSON пробелы в ключах и значениях
        visitors.forEach(v -> {
            v.setName(trim(v.getName()));
            v.setSurname(trim(v.getSurname()));
            v.setPhone(trim(v.getPhone()));
            if (v.getFavoriteBooks() != null) {
                v.getFavoriteBooks().forEach(b -> {
                    b.setName(trim(b.getName()));
                    b.setAuthor(trim(b.getAuthor()));
                    b.setIsbn(trim(b.getIsbn()));
                    b.setPublisher(trim(b.getPublisher()));
                });
            }
        });

        task1(visitors);
        task2(visitors);
        task3(visitors);
        task4(visitors);
        task5(visitors);
        task6(visitors);
    }

    private static String trim(String s) { return s == null ? null : s.trim(); }

    private static void task1(List<Visitor> visitors) {
        System.out.println("=== Задание 1: Посетители ===");
        visitors.forEach(v -> System.out.println(v.getName() + " " + v.getSurname()));
        System.out.println("Всего: " + visitors.stream().count());
    }

    private static void task2(List<Visitor> visitors) {
        System.out.println("\n=== Задание 2: Уникальные книги ===");
        List<Book> unique = visitors.stream()
                .flatMap(v -> v.getFavoriteBooks().stream())
                .distinct()
                .collect(Collectors.toList());
        unique.forEach(b -> System.out.println(b.getName() + " — " + b.getAuthor()));
        System.out.println("Всего уникальных: " + unique.size());
    }

    private static void task3(List<Visitor> visitors) {
        System.out.println("\n=== Задание 3: Сортировка по году ===");
        visitors.stream()
                .flatMap(v -> v.getFavoriteBooks().stream())
                .distinct()
                .sorted(Comparator.comparingInt(Book::getPublishingYear))
                .forEach(b -> System.out.println(b.getPublishingYear() + " — " + b.getName()));
    }

    private static void task4(List<Visitor> visitors) {
        System.out.println("\n=== Задание 4: Jane Austen ===");
        boolean has = visitors.stream()
                .flatMap(v -> v.getFavoriteBooks().stream())
                .anyMatch(b -> "Jane Austen".equals(b.getAuthor()));
        System.out.println("Есть Jane Austen: " + has);
    }

    private static void task5(List<Visitor> visitors) {
        System.out.println("\n=== Задание 5: Максимум книг ===");
        int max = visitors.stream()
                .mapToInt(v -> v.getFavoriteBooks().size())
                .max().orElse(0);
        System.out.println("Максимум: " + max);
    }

    private static void task6(List<Visitor> visitors) {
        System.out.println("\n=== Задание 6: SMS ===");
        double avg = visitors.stream()
                .mapToInt(v -> v.getFavoriteBooks().size())
                .average().orElse(0);
        System.out.println("Среднее по всем: " + avg);

        List<SmsMessage> messages = visitors.stream()
                .filter(Visitor::isSubscribed)
                .map(v -> {
                    int size = v.getFavoriteBooks().size();
                    String text = size > avg ? "you are a bookworm"
                            : size < avg ? "read more" : "fine";
                    return new SmsMessage(v.getPhone(), text);
                })
                .collect(Collectors.toList());

        messages.forEach(m -> System.out.println(m.getPhoneNumber() + ": " + m.getMessage()));
    }
}