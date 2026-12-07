public class Archer extends BaseCharacter {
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
        int damage = 5;

        if (weapon != null) {
            damage = weapon.getDamage();
        }

        target.takeDamage(damage);
        target.takeDamage(damage);
    }
}