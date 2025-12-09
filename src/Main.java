import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        String[] words = {"Empire", "Revolution", "Monarchy", "War", "Treaty", "Dynasty", "Civilization", "Entente", "Union"};

        System.out.println("Вихідний масив рядків:");
        Arrays.stream(words).forEach(System.out::println);

        // Обчислення середньої довжини рядка
        double averageLength = Arrays.stream(words)
                .mapToInt(String::length)
                .average()
                .orElse(0);

        System.out.printf("\nСередня довжина рядка: %.2f\n", averageLength);

        // Рядки коротші за середню
        List<String> shorter = Arrays.stream(words)
                .filter(w -> w.length() < averageLength)
                .collect(Collectors.toList());

        // Рядки довші за середню
        List<String> longer = Arrays.stream(words)
                .filter(w -> w.length() > averageLength)
                .collect(Collectors.toList());

        System.out.println("\nРядки довші за середню довжину:");
        longer.forEach(System.out::println);

        System.out.println("\nРядки коротші за середню довжину:");
        shorter.forEach(System.out::println);
    }
}