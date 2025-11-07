package arena;

public class SmallArena extends Arena {
    public SmallArena() {
        super("Мала арена", 2);
    }

    @Override
    public int getDistance() {
        return 1;
    }
}
