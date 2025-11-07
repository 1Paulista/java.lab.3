package battle;

import droids.Droid;
import java.util.List;

public interface BattleStrategy {
    Droid selectAttacker(List<Droid> team);
    Droid selectDefender(List<Droid> team);
}
