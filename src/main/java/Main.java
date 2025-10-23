import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Map<String, String>> table = Arrays.asList(
                Map.of("Имя", "Кирилл", "Возраст", "26", "Должность", "Middle java dev", "Зарплата", "150000 руб"),
                Map.of("Имя", "Виталий", "Возраст", "28", "Должность", "Senior java automation QA", "Зарплата", "2000$"),
                Map.of("Имя", "Александр", "Возраст", "31", "Должность", "junior functional tester", "Зарплата", "50000 руб"),
                Map.of("Имя", "Дементий", "Возраст", "35", "Должность", "dev-ops", "Зарплата", "1500$")
        );

        List<String> youngEmployees = table.stream()
                .filter(map -> Integer.parseInt(map.get("Возраст")) < 30)
                .map(map -> map.get("Имя"))
                .collect(Collectors.toList());
        System.out.println("Имена сотрудников младше 30: " + youngEmployees);

        List<String> rubEmployees = table.stream()
                .filter(map -> map.get("Зарплата").contains("руб"))
                .map(map -> map.get("Имя"))
                .collect(Collectors.toList());
        System.out.println("Имена сотрудников с зарплатой в рублях: " + rubEmployees);

        double averageAge = table.stream()
                .mapToInt(map -> Integer.parseInt(map.get("Возраст")))
                .average()
                .orElse(0.0);
        System.out.println("Средний возраст сотрудников: " + averageAge);
    }
}
