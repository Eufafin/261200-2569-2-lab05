public class Archer extends BaseCharacter {
    int shot = 10;
    public Archer() {
        super(120, 50, 1, 15.0);
    }
    @Override
    public void equipWeapon(Weapon weapon) {
        if (weapon instanceof Bow) {
            super.equipWeapon(weapon);
        } else {
            System.out.println("Archer ใช้ได้เฉพาะ Bow");
        }
    }

    @Override
    public void useSpecialAbility(Character target) {
        rapidFire(target);
    }

    public void rapidFire(Character target) {

        int damage = 10;
        int manaCost = 40;

        if (mana < manaCost) {
            System.out.println("Mana ไม่พอ");
            return;
        }

        mana -= manaCost;

        if (weapon != null) {
            damage = (int) (shot * (1 + (0.05*weapon.getDamage())));
        }
            target.takeDamage(damage);
    }
}