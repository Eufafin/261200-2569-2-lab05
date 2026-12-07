public class Mage extends BaseCharacter {
    public Mage() {
        super(100, 200, 1, 8.0);
    }

    @Override
    public void equipWeapon(Weapon weapon) {
        if (weapon instanceof Wand) {
            super.equipWeapon(weapon);
        } else {
            System.out.println("Mage ใช้ได้เฉพาะ Wand");
        }
    }

    @Override
    public void useSpecialAbility(Character target) {
        castSpell(target);
    }

    public void castSpell(Character target) {
        int manaCost = 20;

        if (mana < manaCost) {
            System.out.println("Mana ไม่พอ");
            return;
        }

        mana -= manaCost;

        int damage = 25 + getBonusMagicDamage();
        if (weapon != null) {
            damage += weapon.getDamage();
        }
        target.takeDamage(damage);

        System.out.println("Mage ใช้เวทมนตร์ ทำความเสียหาย " + damage);
    }
}