// BattleVisualizer.java
package visualization;

import droids.Droid;
import droids.FastDroid;
import droids.HeavyDroid;
import droids.SniperDroid;
import droids.BalancedDroid;
import java.util.HashMap;
import java.util.Map;

public class BattleVisualizer {
    private static final Map<Class<? extends Droid>, String[]> droidSymbols = new HashMap<>();

    static {
        droidSymbols.put(FastDroid.class, new String[] {
                "     _____    ",
                " ___/     \\___",
                "|___  😎  ___|",
                "    \\_____/   ",
                "     |   |    ",
                "    /     \\   "
        });

        droidSymbols.put(HeavyDroid.class, new String[] {
                "     _____    ",
                " ___/     \\___",
                "|___  💪  ___|",
                "    \\_____/   ",
                "     |   |    ",
                "    /     \\   "
        });

        droidSymbols.put(SniperDroid.class, new String[] {
                "     _____    ",
                " ___/     \\___",
                "|___  😈  ___|",
                "    \\_____/   ",
                "     |   |    ",
                "    /     \\   "
        });

        droidSymbols.put(BalancedDroid.class, new String[] {
                "     _____    ",
                " ___/     \\___",
                "|___  😊  ___|",
                "    \\_____/   ",
                "     |   |    ",
                "    /     \\   "
        });
    }

    public static void visualize(Droid droid1, Droid droid2, int health1, int health2, String message) {
        System.out.println("\033[H\033[2J"); // Очистити консоль
        System.out.println("=== Бій ===");
        System.out.println(message);

        String[] droid1Symbol = getDroidSymbol(droid1);
        String[] droid2Symbol = getDroidSymbol(droid2);

        // Вивести ASCII-графіку дроїдів
        for (int i = 0; i < droid1Symbol.length; i++) {
            System.out.print(droid1Symbol[i]);
            System.out.print("      ");
            System.out.print(droid2Symbol[i]);
            if (i == 2) {
                System.out.printf("   %s (HP: %d)      vs      %s (HP: %d)", droid1.getName(), health1, droid2.getName(), health2);
            }
            System.out.println();
        }
    }

    private static String[] getDroidSymbol(Droid droid) {
        for (Map.Entry<Class<? extends Droid>, String[]> entry : droidSymbols.entrySet()) {
            if (entry.getKey().isInstance(droid)) {
                return entry.getValue();
            }
        }
        return new String[] {
                "     _____    ",
                " ___/     \\___",
                "|___  🤖  ___|",
                "    \\_____/   ",
                "     |   |    ",
                "    /     \\   "
        };
    }
}
