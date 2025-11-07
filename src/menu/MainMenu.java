// MainMenu.java
package menu;

import java.util.HashSet;
import java.util.Set;

import droids.*;
import battle.*;
import arena.*;
import visualization.BattleVisualizer;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainMenu {
    private List<Droid> droids = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- Битва дроїдів ---");
            System.out.println("1. Створити дроїда");
            System.out.println("2. Показати список дроїдів");
            System.out.println("3. Запустити бій 1 на 1");
            System.out.println("4. Запустити командний бій");
            System.out.println("5. Відремонтувати всіх дроїдів");
            System.out.println("6. Записати бій у файл");
            System.out.println("7. Відтворити бій з файлу");
            System.out.println("8. Завантажити дроїдів з файлу");
            System.out.println("9. Зберегти всіх створених дроїдів у файл");
            System.out.println("10. Вийти");
            System.out.print("Оберіть опцію: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: createDroid(); break;
                case 2: showDroids(); break;
                case 3: start1v1Battle(); break;
                case 4: startTeamBattle(); break;
                case 5: repairAllDroids(); break;
                case 6: saveBattle(); break;
                case 7: replayBattle(); break;
                case 8: loadDroidsFromFile(); break;
                case 9: saveDroidsToFile(); break;
                case 10: System.exit(0);
                default: System.out.println("Невірний вибір!");
            }
        }
    }

    private void createDroid() {
        System.out.println("\n--- Підказки ---");
        System.out.println("1. Швидкий дроїд: кращий на малих аренах, висока швидкість атаки.");
        System.out.println("2. Важкий дроїд: кращий на великих аренах, висока броня та здоров'я.");
        System.out.println("3. Снайперський дроїд: кращий на великих аренах, висока точність та дальність.");
        System.out.println("4. Збалансований дроїд: універсальний, підходить для будь-якої арени.");

        System.out.println("\n--- Створення дроїда ---");
        System.out.println("1. Швидкий дроїд");
        System.out.println("2. Важкий дроїд");
        System.out.println("3. Снайперський дроїд");
        System.out.println("4. Збалансований дроїд");
        System.out.print("Оберіть тип: ");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Введіть ім'я дроїда: ");
        String name = scanner.nextLine();

        Droid droid;
        switch (type) {
            case 1: droid = new FastDroid(name); break;
            case 2: droid = new HeavyDroid(name); break;
            case 3: droid = new SniperDroid(name); break;
            case 4: droid = new BalancedDroid(name); break;
            default: System.out.println("Невірний тип!"); return;
        }

        droids.add(droid);
        System.out.println("Дроїд " + droid.getName() + " створено!");
    }

    private void showDroids() {
        System.out.println("\n--- Список дроїдів ---");
        if (droids.isEmpty()) {
            System.out.println("Немає створених дроїдів.");
        } else {
            for (int i = 0; i < droids.size(); i++) {
                System.out.println((i + 1) + ". " + droids.get(i));
            }
        }
    }

    private void start1v1Battle() {
        if (droids.size() < 2) {
            System.out.println("Потрібно мінімум 2 дроїди для бою!");
            return;
        }
        showDroids();
        System.out.print("Оберіть номер першого дроїда: ");
        int index1 = readIntInRange(1, droids.size()) - 1;

        int index2;
        do {
            System.out.print("Оберіть номер другого дроїда (не той самий): ");
            index2 = readIntInRange(1, droids.size()) - 1;
            if (index2 == index1) {
                System.out.println("Не можна обирати одного й того ж дроїда!");
            }
        } while (index2 == index1);


        Droid droid1 = droids.get(index1);
        Droid droid2 = droids.get(index2);

        System.out.println("Оберіть арену:");
        System.out.println("1. Мала арена");
        System.out.println("2. Велика арена");
        System.out.println("3. Темна арена");
        System.out.print("Оберіть арену: ");
        int arenaChoice = scanner.nextInt();

        Arena arena;
        switch (arenaChoice) {
            case 1: arena = new SmallArena(); break;
            case 2: arena = new LargeArena(); break;
            case 3: arena = new DarkArena(); break;
            default: System.out.println("Невірний вибір!"); return;
        }

        Battle battle = new Battle(droid1, droid2, arena);
        battle.start();

        System.out.print("Бажаєте зберегти бій у файл? (так/ні): ");
        String answer = scanner.next();
        if (answer.equalsIgnoreCase("так")) {
            System.out.print("Введіть ім'я файлу: ");
            String filename = scanner.next();
            battle.getBattleLog().saveToFile(filename);
        }
    }

    private void startTeamBattle() {
        if (droids.size() < 2) {
            System.out.println("Потрібно мінімум 2 дроїди для командного бою!");
            return;
        }

        Set<Integer> usedIndexes = new HashSet<>();

        System.out.println("\n--- Формування команд ---");
        showDroids();

        System.out.print("Скільки дроїдів у команді 1? ");
        int teamSize1 = readIntInRange(1, droids.size());
        List<Droid> team1 = new ArrayList<>();

        for (int i = 0; i < teamSize1; i++) {
            int index;
            do {
                System.out.print("Оберіть номер дроїда для команди 1: ");
                index = readIntInRange(1, droids.size()) - 1;
                if (usedIndexes.contains(index)) {
                    System.out.println("Цей дроїд вже обраний. Виберіть іншого.");
                }
            } while (usedIndexes.contains(index));
            usedIndexes.add(index);
            team1.add(droids.get(index));
        }

        System.out.print("Скільки дроїдів у команді 2? ");
        int teamSize2 = readIntInRange(1, droids.size() - teamSize1);
        List<Droid> team2 = new ArrayList<>();

        for (int i = 0; i < teamSize2; i++) {
            int index;
            do {
                System.out.print("Оберіть номер дроїда для команди 2: ");
                index = readIntInRange(1, droids.size()) - 1;
                if (usedIndexes.contains(index)) {
                    System.out.println("Цей дроїд вже обраний. Виберіть іншого.");
                }
            } while (usedIndexes.contains(index));
            usedIndexes.add(index);
            team2.add(droids.get(index));
        }

        System.out.println("Оберіть арену:");
        System.out.println("1. Мала арена");
        System.out.println("2. Велика арена");
        System.out.println("3. Темна арена");
        int arenaChoice = readIntInRange(1, 3);

        Arena arena;
        switch (arenaChoice) {
            case 1: arena = new SmallArena(); break;
            case 2: arena = new LargeArena(); break;
            case 3: arena = new DarkArena(); break;
            default: System.out.println("Невірний вибір!"); return;
        }

        System.out.println("Оберіть стратегію для команди 2:");
        System.out.println("1. Випадковий вибір");
        System.out.println("2. Атакувати найслабшого");
        int strategyChoice = readIntInRange(1, 2);

        BattleStrategy strategy;
        switch (strategyChoice) {
            case 1: strategy = new RandomStrategy(); break;
            case 2: strategy = new WeakestFirstStrategy(); break;
            default: System.out.println("Невірний вибір!"); return;
        }

        TeamBattle teamBattle = new TeamBattle(team1, team2, arena, strategy);
        teamBattle.start();

        System.out.print("Бажаєте зберегти бій у файл? (так/ні): ");
        String answer = scanner.nextLine();
        if (answer.equalsIgnoreCase("так")) {
            System.out.print("Введіть ім'я файлу: ");
            String filename = scanner.nextLine();
            teamBattle.getBattleLog().saveToFile(filename);
        }
    }


    private void repairAllDroids() {
        if (droids.isEmpty()) {
            System.out.println("Немає створених дроїдів для ремонту.");
            return;
        }

        for (Droid droid : droids) {
            if (droid instanceof FastDroid) {
                FastDroid fastDroid = (FastDroid) droid;
                fastDroid.health = 50;
                fastDroid.damage = 10;
                fastDroid.armor = 5;
                fastDroid.attackSpeed = 2.0;
                fastDroid.regeneration = 2;
                fastDroid.attackRange = 2;
                fastDroid.precision = 0.8;
            } else if (droid instanceof HeavyDroid) {
                HeavyDroid heavyDroid = (HeavyDroid) droid;
                heavyDroid.health = 150;
                heavyDroid.damage = 30;
                heavyDroid.armor = 20;
                heavyDroid.attackSpeed = 0.5;
                heavyDroid.regeneration = 1;
                heavyDroid.attackRange = 1;
                heavyDroid.precision = 0.6;
            } else if (droid instanceof SniperDroid) {
                SniperDroid sniperDroid = (SniperDroid) droid;
                sniperDroid.health = 70;
                sniperDroid.damage = 25;
                sniperDroid.armor = 10;
                sniperDroid.attackSpeed = 1.0;
                sniperDroid.regeneration = 1;
                sniperDroid.attackRange = 5;
                sniperDroid.precision = 0.9;
            } else if (droid instanceof BalancedDroid) {
                BalancedDroid balancedDroid = (BalancedDroid) droid;
                balancedDroid.health = 100;
                balancedDroid.damage = 15;
                balancedDroid.armor = 15;
                balancedDroid.attackSpeed = 1.0;
                balancedDroid.regeneration = 3;
                balancedDroid.attackRange = 3;
                balancedDroid.precision = 0.7;
            }
        }

        System.out.println("Всі дроїди відремонтовані до стандартних значень!");
    }

    private void saveBattle() {
        System.out.println("Функція збереження бою доступна після проведення бою.");
    }

    private void replayBattle() {
        System.out.print("Введіть ім'я файлу для відтворення бою: ");
        String filename = scanner.nextLine();
        BattleLog battleLog = BattleLog.loadFromFile(filename);
        battleLog.replay();
    }

    private void loadDroidsFromFile() {
        System.out.print("Введіть ім'я файлу для завантаження дроїдів: ");
        String filename = scanner.nextLine();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 2) continue;
                String type = parts[0].trim();
                String name = parts[1].trim();
                Droid droid;
                switch (type) {
                    case "FastDroid": droid = new FastDroid(name); break;
                    case "HeavyDroid": droid = new HeavyDroid(name); break;
                    case "SniperDroid": droid = new SniperDroid(name); break;
                    case "BalancedDroid": droid = new BalancedDroid(name); break;
                    default: continue;
                }
                droids.add(droid);
                System.out.println("Дроїд " + droid.getName() + " завантажено!");
            }
        } catch (IOException e) {
            System.err.println("Помилка при завантаженні дроїдів: " + e.getMessage());
        }
    }

    private void saveDroidsToFile() {
        if (droids.isEmpty()) {
            System.out.println("Немає дроїдів для збереження.");
            return;
        }

        System.out.print("Введіть ім'я файлу для збереження: ");
        String filename = scanner.nextLine();

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Droid droid : droids) {
                String type = droid.getClass().getSimpleName();
                String name = droid.getName();
                writer.println(type + "," + name);
            }
            System.out.println("Дроїди успішно збережені у файл: " + filename);
        } catch (IOException e) {
            System.err.println("Помилка при збереженні дроїдів: " + e.getMessage());
        }
    }

    private int readIntInRange(int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= min && value <= max) return value;
                System.out.print("Введіть число від " + min + " до " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Це не число. Спробуйте ще раз: ");
            }
        }
    }

    public static void main(String[] args) {
        new MainMenu().start();
    }
}
