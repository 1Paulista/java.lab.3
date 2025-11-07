// RandomStrategy.java
package battle;

import droids.Droid;
import java.util.List;
import java.util.Random;

public class RandomStrategy implements BattleStrategy {
    private Random random = new Random();

    @Override
    public Droid selectAttacker(List<Droid> team) {
        return team.get(random.nextInt(team.size()));
    }

    @Override
    public Droid selectDefender(List<Droid> team) {
        return team.get(random.nextInt(team.size()));
    }
}
