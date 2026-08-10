//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Задача 1
    System.out.println("\n\tЗадача №1\n");
    for (int i = 1; i <= 10; i++) {
        System.out.println(i);
    }

    // Задача 2
    System.out.println("\n\tЗадача №2\n");
    for (int i = 10; i >= 1; i--) {
        System.out.println(i);
    }

    // Задача 3
    System.out.println("\n\tЗадача №3\n");
    for (int i = 0; i <= 17; i += 2) {
        System.out.println(i);
    }

    // Задача 4
    System.out.println("\n\tЗадача №4\n");
    for (int i = 10; i >= -10; i--) {
        System.out.println(i);
    }

    // Задача 5
    System.out.println("\n\tЗадача №5\n");
    for (int year = 1904; year <= 2096; year += 4) {
        System.out.println(year + " год является високосным");
    }

    // Задача 6
    System.out.println("\n\tЗадача №6\n");
    for (int i = 7; i <= 98; i += 7) {
        System.out.print(i + " ");
    }
    System.out.println();

    // Задача 7
    System.out.println("\n\tЗадача №7\n");
    for (int i = 1; i <= 512; i *= 2) {
        System.out.print(i + " ");
    }
    System.out.println();

    // Задача 8
    System.out.println("\n\tЗадача №8\n");
    int monthlyDeposit = 29000;
    int totalSavings = 0;
    for (int month = 1; month <= 12; month++) {
        totalSavings += monthlyDeposit;
        System.out.println("Месяц " + month + ", сумма накоплений равна " + totalSavings + " рублей");
    }

    // Задача 9
    System.out.println("\n\tЗадача №9\n");
    double savings = 0.0;
    double monthlyRate = 0.01;
    for (int month = 1; month <= 12; month++) {
        savings = savings + savings * monthlyRate;
        savings += monthlyDeposit;
        System.out.printf("Месяц %d, сумма накоплений равна %.2f рублей\n", month, savings);
    }

    // Задача 10
    System.out.println("\n\tЗадача №10\n");
    int number = 2;
    for (int i = 1; i <= 10; i++) {
        System.out.println(number + "*" + i + "=" + (number * i));


    }
}