package arena;

import java.util.Random;

public class DarkArena extends Arena {
    private Random random = new Random();

    public DarkArena() {
        super("Темна арена", 3);
    }

    @Override
    public int getDistance() {
        return random.nextInt(3) + 1;
    }

    public double applyPrecisionEffect(double precision) {
        return precision * 0.8;
    }

    public double applySpeedEffect(double attackSpeed) {
        return attackSpeed * 0.9;
    }
}
