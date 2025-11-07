// Battle.java
package battle;

import droids.Droid;
import arena.Arena;
import visualization.BattleVisualizer;
import java.util.Scanner;

public class Battle {
    private Droid droid1;
    private Droid droid2;
    private Arena arena;
    private BattleLog battleLog = new BattleLog();
    private Scanner scanner = new Scanner(System.in);

    public Battle(Droid droid1, Droid droid2, Arena arena) {
        this.droid1 = droid1;
        this.droid2 = droid2;
        this.arena = arena;
    }

    public void start() {
        System.out.println("Бій розпочато на арені: " + arena.getName());
        battleLog.addEntry("Бій розпочато між " + droid1.getName() + " та " + droid2.getName() + " на арені " + arena.getName());
        giveArenaHint();

        System.out.println("\n--- Виберіть режим бою ---");
        System.out.println("1. Інтерактивний режим (ви керуєте дроїдом)");
        System.out.println("2. Автоматичний режим");
        System.out.print("Оберіть режим: ");
        int mode = scanner.nextInt();
        scanner.nextLine();

        if (mode == 1) {
            interactiveBattle();
        } else {
            automaticBattle();
        }
    }

    private void interactiveBattle() {
        while (droid1.getHealth() > 0 && droid2.getHealth() > 0) {
            int distance = arena.getDistance();

            // Гравець керує дроїдом 1
            System.out.println("\n--- Ваш хід ---");
            System.out.println("1. Атакувати");
            System.out.println("2. Захищатися");
            System.out.println("3. Регенеруватися\n");
            System.out.print("Оберіть дію: ");
            String input = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Некоректне введення! Пропуск ходу.");
                choice = -1;
            }


            switch (choice) {
                case 1:
                    int damage1 = droid1.attack(droid2, distance);
                    droid2.setHealth(droid2.getHealth() - damage1);
                    String message1 = String.format(
                            "%s атакує %s на %d одиниць шкоди! Здоров'я %s: %d",
                            droid1.getName(), droid2.getName(), damage1, droid2.getName(), droid2.getHealth()
                    );
                    battleLog.addEntry(message1);
                    BattleVisualizer.visualize(droid1, droid2, droid1.getHealth(), droid2.getHealth(), message1);
                    break;
                case 2:
                    System.out.println(droid1.getName() + " захищається!");
                    battleLog.addEntry(droid1.getName() + " захищається!");
                    droid1.armor += 5;
                    break;
                case 3:
                    System.out.println(droid1.getName() + " регенерується!");
                    battleLog.addEntry(droid1.getName() + " регенерується!");
                    droid1.regenerate();
                    droid1.regenerate();
                    break;
                default:
                    System.out.println("Невірний вибір! Пропуск ходу.");
                    break;
            }

            if (droid2.getHealth() <= 0) break;

            // Хід дроїда 2 (автоматично)
            int damage2 = droid2.attack(droid1, distance);
            droid1.setHealth(droid1.getHealth() - damage2);
            String message2 = String.format(
                    "%s атакує %s на %d одиниць шкоди! Здоров'я %s: %d",
                    droid2.getName(), droid1.getName(), damage2, droid1.getName(), droid1.getHealth()
            );
            battleLog.addEntry(message2);
            BattleVisualizer.visualize(droid1, droid2, droid1.getHealth(), droid2.getHealth(), message2);

            droid1.regenerate();
            droid2.regenerate();

            System.out.println("\nНатисніть Enter, щоб перейти до наступного раунду...");
            scanner.nextLine();
        }

        printResult();
    }

    private void automaticBattle() {
        while (droid1.getHealth() > 0 && droid2.getHealth() > 0) {
            int distance = arena.getDistance();

            // Дроїд 1 атакує
            int damage1 = droid1.attack(droid2, distance);
            droid2.setHealth(droid2.getHealth() - damage1);
            String message1 = String.format(
                    "%s атакує %s на %d одиниць шкоди! Здоров'я %s: %d",
                    droid1.getName(), droid2.getName(), damage1, droid2.getName(), droid2.getHealth()
            );
            battleLog.addEntry(message1);
            BattleVisualizer.visualize(droid1, droid2, droid1.getHealth(), droid2.getHealth(), message1);

            if (droid2.getHealth() <= 0) break;

            // Дроїд 2 атакує
            int damage2 = droid2.attack(droid1, distance);
            droid1.setHealth(droid1.getHealth() - damage2);
            String message2 = String.format(
                    "%s атакує %s на %d одиниць шкоди! Здоров'я %s: %d",
                    droid2.getName(), droid1.getName(), damage2, droid1.getName(), droid1.getHealth()
            );
            battleLog.addEntry(message2);
            BattleVisualizer.visualize(droid1, droid2, droid1.getHealth(), droid2.getHealth(), message2);

            droid1.regenerate();
            droid2.regenerate();

            System.out.println("\nНатисніть Enter, щоб перейти до наступного раунду...");
            scanner.nextLine();
        }

        printResult();

    }

    private void printResult() {
        if (droid1.getHealth() <= 0) {
            String result = droid2.getName() + " переміг!";
            System.out.println(result);
            battleLog.addEntry(result);
        } else {
            String result = droid1.getName() + " переміг!";
            System.out.println(result);
            battleLog.addEntry(result);
        }
    }

    private void giveArenaHint() {
        System.out.println("\n--- Підказка для арени " + arena.getName() + " ---");
        if (arena instanceof arena.SmallArena) {
            System.out.println("На малій арені краще атакувати, оскільки відстань мінімальна.");
        } else if (arena instanceof arena.LargeArena) {
            System.out.println("На великій арені краще використовувати дроїдів з високою дальністю атаки.");
        } else if (arena instanceof arena.DarkArena) {
            System.out.println("На темній арені точність і швидкість знижуються. Краще захищатися або регенеруватися.");
        }
    }

    public BattleLog getBattleLog() {
        return battleLog;
    }
}
