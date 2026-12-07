public interface Character {
    int getHP();
    int getMaxHP();

    int getMana();
    int getMaxMana();

    int getLevel();
    String getInfo();
    double getRunSpeed();
    double getAttackSpeed();

    void attack(Character target);
    void takeDamage(int damage);

    void equipWeapon(Weapon weapon);
    void unequipWeapon();

    void equipShield(Shield shield);
    void unequipShield();

    void equipAccessory(Accessory accessory);
    void unequipAccessory(Accessory.AccessoryType type);

    void useSpecialAbility(Character target);
}