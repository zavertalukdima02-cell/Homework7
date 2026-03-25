public class Main {
    public static void main(String[] args) {
        // Задание 1
        System.out.println("Задание номер 1");
        int firstFriday = 5;
        for (int i = 1; i <= 31; i++) {
            if (i % 7 == 0)
                System.out.println("Сегодня пятница " + i + ".06.2021. Необходимо подготовить отчет");
        }
        // Задание 2
        System.out.println("Задание номер 2");
        int distance = 42195;
        int meters = 500;
        System.out.println("Гонка началась!");
        do {
            System.out.println("Держись осталось " + distance + " метров!");
            distance = distance - meters;
        } while (distance >= 0);
        System.out.println("Гонка закончилась!");
        // используем for
        int distance1 = 42195;
        int run = 500;
        System.out.println("Гонка началась");
        for (int i = 0; distance1 > 0; i++) {
            distance1 = distance1 - run;
            System.out.println("Держись осталось " + distance1 + " метров!");
        }
        System.out.println("Гонка закончилась!");
        // Задание 3
        System.out.println("Задание номер 3");
        int money = 10_000;
        int day = 0;
        while (money > 0) {
            day++;
            if (day % 5 == 0)
                continue;
            money = money - 100;
        }
        System.out.println("Количество дней равно " + day + " !");
        // For
        int cash = 10_000;
        int days = 0;
        int i = 0;
        for (; cash > 0; i++) {
            days++;
            if (days % 5 == 0)
                continue;
            cash = cash - 100;

        }
        System.out.println("Количество дней равно " + days + " !");
        //Задание 4
        System.out.println("Задание номер 4");
        int month = 0;
        double total = 0;

        while (total < 12_000_000) {
            total += 15000;
            month++;
            if (month % 6 == 0) {
                total *= 1.07;
            }
            System.out.printf("Месяц %d: Сумма %.2f%n", month, total);
            if (total >= 12_000_000) {
                break;
            }
            // Задание 5
            System.out.println("Задание номер 5");

            int charge = 20;
            int minute = 0;
            int overheats = 0;

            while (charge < 100 && overheats < 3) {
                minute++;
                charge++;
                if (minute % 10 == 0) {
                    overheats++;
                    System.out.println("Внимание! Перегрев №" + overheats + ". Остываем 2 минуты...");
                    minute += 2;
                    continue;
                }
                System.out.println("Минута " + minute + ": Заряд " + charge + "%");
            }
            if (overheats >= 3) {
                System.out.println("Зарядка прервана: критический перегрев!");
            } else {
                System.out.println("Зарядка окончена. Итоговое время: " + minute + " мин.");
            }
        }
    }
}

