import java.util.Random;

public class FireAttack extends AttackBase {
    @Override
    public int getDamage(Random rand) {
        return rand.nextInt(30) + 1 + 10;
    }
}