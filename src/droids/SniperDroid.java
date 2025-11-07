package droids;

public class SniperDroid extends Droid {
    public SniperDroid(String name) {
        super(name, 70, 25, 10, 1.0, 1, 5, 0.9);
    }

    @Override
    public int attack(Droid target, int distance) {
        if (distance > attackRange) return 0;
        double hitChance = precision * (1 - 0.02 * distance);
        if (Math.random() < hitChance) {
            return (int) (damage * (1 - target.armor / 100.0));
        }
        return 0;
    }
}
