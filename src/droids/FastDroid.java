package droids;

import java.util.Random;

public class FastDroid extends Droid {
    public FastDroid(String name) {
        super(name, 50, 10, 5, 2.0, 2, 2, 0.8);
    }

    @Override
    public int attack(Droid target, int distance) {
        if (distance > attackRange) return 0;
        double hitChance = precision * (1 - 0.1 * distance);
        if (Math.random() < hitChance) {
            return (int) (damage * (1 - target.armor / 100.0));
        }
        return 0;
    }
}
