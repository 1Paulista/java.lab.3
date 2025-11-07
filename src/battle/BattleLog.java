package battle;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BattleLog {
    private List<String> logEntries = new ArrayList<>();

    public void addEntry(String entry) {
        logEntries.add(entry);
    }

    public void saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (String entry : logEntries) {
                writer.println(entry);
            }
            System.out.println("Бій збережено у файл: " + filename);
        } catch (IOException e) {
            System.err.println("Помилка при збереженні бою: " + e.getMessage());
        }
    }

    public static BattleLog loadFromFile(String filename) {
        BattleLog battleLog = new BattleLog();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                battleLog.addEntry(line);
            }
            System.out.println("Бій завантажено з файлу: " + filename);
        } catch (IOException e) {
            System.err.println("Помилка при завантаженні бою: " + e.getMessage());
        }
        return battleLog;
    }

    public void replay() {
        for (String entry : logEntries) {
            System.out.println(entry);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
