package droids;

public class BalancedDroid extends Droid {
    public BalancedDroid(String name) {
        super(name, 100, 15, 15, 1.0, 3, 3, 0.7);
    }

    @Override
    public int attack(Droid target, int distance) {
        if (distance > attackRange) return 0;
        double hitChance = precision * (1 - 0.05 * distance);
        if (Math.random() < hitChance) {
            return (int) (damage * (1 - target.armor / 100.0));
        }
        return 0;
    }
}
