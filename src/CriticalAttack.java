import java.util.Random;

public class CriticalAttack extends AttackBase {
    @Override
    public int getDamage(Random rand) {
        int dmg = rand.nextInt(30) + 1;
        if(rand.nextInt(100) < 30) dmg *= 2;
        return dmg;
    }
}