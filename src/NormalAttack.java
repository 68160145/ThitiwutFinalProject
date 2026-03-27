import java.util.Random;

public class NormalAttack extends AttackBase {
    @Override
    public int getDamage(Random rand) {
        return rand.nextInt(30) + 1;
    }
}