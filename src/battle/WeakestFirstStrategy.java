// WeakestFirstStrategy.java
package battle;

import droids.Droid;
import java.util.List;
import java.util.Random;
import java.util.Comparator;

public class WeakestFirstStrategy implements BattleStrategy {
    @Override
    public Droid selectAttacker(List<Droid> team) {
        return team.get(new Random().nextInt(team.size()));
    }

    @Override
    public Droid selectDefender(List<Droid> team) {
        return team.stream().min(Comparator.comparingInt(Droid::getHealth)).orElse(null);
    }
}

