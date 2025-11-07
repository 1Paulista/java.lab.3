package arena;

public abstract class Arena {
    protected String name;
    protected int size;

    public Arena(String name, int size) {
        this.name = name;
        this.size = size;
    }

    public abstract int getDistance();

    public String getName() {
        return name;
    }
}
