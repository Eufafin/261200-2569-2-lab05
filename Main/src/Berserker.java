public class Berserker extends BaseCharacter {
    public Berserker() {
        super(200, 30, 1, 10.0);
    }

    @Override
    public void useSpecialAbility(Character target) {
        strike(target);
    }

    public void strike(Character target) {
        int damage = 15;

        if (weapon != null) {
            damage = weapon.getDamage() + 10;
        }

        target.takeDamage(damage);
        System.out.println("Berserker ใช้ Strike ทำความเสียหาย " + damage);
    }
}