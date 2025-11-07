// TeamBattle.java
package battle;

import droids.Droid;
import arena.Arena;
import visualization.BattleVisualizer;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class TeamBattle {
    private List<Droid> team1;
    private List<Droid> team2;
    private Arena arena;
    private BattleStrategy strategy;
    private BattleLog battleLog = new BattleLog();
    private Scanner scanner = new Scanner(System.in);

    public TeamBattle(List<Droid> team1, List<Droid> team2, Arena arena, BattleStrategy strategy) {
        this.team1 = new ArrayList<>(team1);
        this.team2 = new ArrayList<>(team2);
        this.arena = arena;
        this.strategy = strategy;
    }

    public void start() {
        System.out.println("Командний бій розпочато на арені: " + arena.getName());
        battleLog.addEntry("Командний бій розпочато на арені " + arena.getName());
        giveArenaHint();

        System.out.println("\n--- Виберіть режим бою ---");
        System.out.println("1. Інтерактивний режим (ви керуєте командою 1)");
        System.out.println("2. Автоматичний режим");
        System.out.print("Оберіть режим: ");
        int mode = scanner.nextInt();
        scanner.nextLine();

        if (mode == 1) {
            interactiveTeamBattle();
        } else {
            automaticTeamBattle();
        }
    }

    private void interactiveTeamBattle() {
        int round = 1;
        while (!team1.isEmpty() && !team2.isEmpty()) {
            System.out.println("\n--- Раунд " + round + " ---");
            battleLog.addEntry("Раунд " + round);

            // Гравець керує командою 1
            System.out.println("\n--- Ваш хід (Команда 1) ---");
            System.out.println("1. Атакувати");
            System.out.println("2. Захищатися");
            System.out.println("3. Регенерувати всю команду");
            System.out.print("Оберіть дію: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    Droid attacker = strategy.selectAttacker(team1);
                    Droid defender = strategy.selectDefender(team2);
                    int distance = arena.getDistance();
                    int damage = attacker.attack(defender, distance);
                    defender.setHealth(defender.getHealth() - damage);
                    String message = String.format(
                            "%s атакує %s на %d одиниць шкоди! Здоров'я %s: %d",
                            attacker.getName(), defender.getName(), damage, defender.getName(), defender.getHealth()
                    );
                    battleLog.addEntry(message);
                    BattleVisualizer.visualize(attacker, defender, attacker.getHealth(), defender.getHealth(), message);

                    if (defender.getHealth() <= 0) {
                        team2.remove(defender);
                        String defeatMessage = defender.getName() + " знищено!";
                        System.out.println(defeatMessage);
                        battleLog.addEntry(defeatMessage);
                    }
                    break;
                case 2:
                    System.out.println("Команда 1 захищається!");
                    battleLog.addEntry("Команда 1 захищається!");
                    for (Droid droid : team1) {
                        droid.armor += 5;
                    }
                    break;
                case 3:
                    System.out.println("Команда 1 регенерується!");
                    battleLog.addEntry("Команда 1 регенерується!");
                    for (Droid droid : team1) {
                        droid.regenerate();
                        droid.regenerate();
                    }
                    break;
                default:
                    System.out.println("Невірний вибір! Пропуск ходу.");
                    break;
            }

            if (team2.isEmpty()) break;

            // Хід команди 2 (автоматично)
            Droid attacker2 = strategy.selectAttacker(team2);
            Droid defender2 = strategy.selectDefender(team1);
            int distance2 = arena.getDistance();
            int damage2 = attacker2.attack(defender2, distance2);
            defender2.setHealth(defender2.getHealth() - damage2);
            String message2 = String.format(
                    "%s атакує %s на %d одиниць шкоди! Здоров'я %s: %d",
                    attacker2.getName(), defender2.getName(), damage2, defender2.getName(), defender2.getHealth()
            );
            battleLog.addEntry(message2);
            BattleVisualizer.visualize(attacker2, defender2, attacker2.getHealth(), defender2.getHealth(), message2);

            if (defender2.getHealth() <= 0) {
                team1.remove(defender2);
                String defeatMessage2 = defender2.getName() + " знищено!";
                System.out.println(defeatMessage2);
                battleLog.addEntry(defeatMessage2);
            }

            // Регенерація
            for (Droid droid : team1) droid.regenerate();
            for (Droid droid : team2) droid.regenerate();

            round++;

            System.out.println("\nНатисніть Enter, щоб перейти до наступного раунду...");
            scanner.nextLine();
        }

        printResult();
    }

    private void automaticTeamBattle() {
        int round = 1;
        while (!team1.isEmpty() && !team2.isEmpty()) {
            System.out.println("\n--- Раунд " + round + " ---");
            battleLog.addEntry("Раунд " + round);

            // Атака команди 1
            if (!team1.isEmpty() && !team2.isEmpty()) {
                Droid attacker = strategy.selectAttacker(team1);
                Droid defender = strategy.selectDefender(team2);
                int distance = arena.getDistance();
                int damage = attacker.attack(defender, distance);
                defender.setHealth(defender.getHealth() - damage);
                String message = String.format(
                        "%s атакує %s на %d одиниць шкоди! Здоров'я %s: %d",
                        attacker.getName(), defender.getName(), damage, defender.getName(), defender.getHealth()
                );
                battleLog.addEntry(message);
                BattleVisualizer.visualize(attacker, defender, attacker.getHealth(), defender.getHealth(), message);

                if (defender.getHealth() <= 0) {
                    team2.remove(defender);
                    String defeatMessage = defender.getName() + " знищено!";
                    System.out.println(defeatMessage);
                    battleLog.addEntry(defeatMessage);
                }
            }

            // Атака команди 2
            if (!team2.isEmpty() && !team1.isEmpty()) {
                Droid attacker2 = strategy.selectAttacker(team2);
                Droid defender2 = strategy.selectDefender(team1);
                int distance2 = arena.getDistance();
                int damage2 = attacker2.attack(defender2, distance2);
                defender2.setHealth(defender2.getHealth() - damage2);
                String message2 = String.format(
                        "%s атакує %s на %d одиниць шкоди! Здоров'я %s: %d",
                        attacker2.getName(), defender2.getName(), damage2, defender2.getName(), defender2.getHealth()
                );
                battleLog.addEntry(message2);
                BattleVisualizer.visualize(attacker2, defender2, attacker2.getHealth(), defender2.getHealth(), message2);

                if (defender2.getHealth() <= 0) {
                    team1.remove(defender2);
                    String defeatMessage2 = defender2.getName() + " знищено!";
                    System.out.println(defeatMessage2);
                    battleLog.addEntry(defeatMessage2);
                }
            }

            // Регенерація
            for (Droid droid : team1) droid.regenerate();
            for (Droid droid : team2) droid.regenerate();

            round++;

            System.out.println("\nНатисніть Enter, щоб перейти до наступного раунду...");
            scanner.nextLine();

        }

        printResult();
    }

    private void printResult() {
        if (team1.isEmpty()) {
            String result = "Команда 2 перемогла!";
            System.out.println(result);
            battleLog.addEntry(result);
        } else {
            String result = "Команда 1 перемогла!";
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
