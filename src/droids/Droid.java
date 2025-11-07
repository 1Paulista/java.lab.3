package droids;

public abstract class Droid {
    protected String name;
    public int health;
    public int damage;
    public int armor;
    public double attackSpeed;
    public int regeneration;
    public int attackRange;
    public double precision;

    public Droid(String name, int health, int damage, int armor, double attackSpeed, int regeneration, int attackRange, double precision) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.armor = armor;
        this.attackSpeed = attackSpeed;
        this.regeneration = regeneration;
        this.attackRange = attackRange;
        this.precision = precision;
    }

    public abstract int attack(Droid target, int distance);

    public void regenerate() {
        this.health += regeneration;
    }

    // Гетери та сетери
    public String getName() { return name; }
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }
    public int getDamage() { return damage; }
    public int getArmor() { return armor; }
    public double getAttackSpeed() { return attackSpeed; }
    public void setAttackSpeed(double attackSpeed) { this.attackSpeed = attackSpeed; }
    public int getRegeneration() { return regeneration; }
    public int getAttackRange() { return attackRange; }
    public double getPrecision() { return precision; }
    public void setPrecision(double precision) { this.precision = precision; }

    @Override
    public String toString() {
        return String.format(
                "%s (HP: %d, Damage: %d, Armor: %d, Speed: %.1f, Regen: %d, Range: %d, Precision: %.1f)",
                name, health, damage, armor, attackSpeed, regeneration, attackRange, precision
        );
    }
}
