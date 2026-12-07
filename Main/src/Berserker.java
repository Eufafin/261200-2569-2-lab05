public class Berserker extends BaseCharacter {
    public Berserker() {
        super(200, 30, 1, 10.0);
    }

    @Override
    public void equipWeapon(Weapon weapon) {
        if (weapon instanceof Sword) {
            super.equipWeapon(weapon);
        } else {
            System.out.println("Berserker ใช้ได้เฉพาะ Sword");
        }
    }

    @Override
    public void useSpecialAbility(Character target) {
        strike(target);
    }

    public void strike(Character target) {
        int damage = 10;
        int manaCost = 25;

        if (mana < manaCost) {
            System.out.println("Mana ไม่พอ");
            return;
        }

        mana -= manaCost;

        if (weapon != null) {
            damage += weapon.getDamage();
        }

        target.takeDamage(damage);
        System.out.println("Berserker ใช้ Strike ทำความเสียหาย " + damage);
    }
}