package droids;

public class HeavyDroid extends Droid {
    public HeavyDroid(String name) {
        super(name, 150, 30, 20, 0.5, 1, 1, 0.6);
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
