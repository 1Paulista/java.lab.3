package arena;

import java.util.Random;

public class LargeArena extends Arena {
    private Random random = new Random();

    public LargeArena() {
        super("Велика арена", 5);
    }

    @Override
    public int getDistance() {
        return random.nextInt(5) + 1;
    }
}
