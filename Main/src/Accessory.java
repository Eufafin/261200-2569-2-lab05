public interface Accessory {
    String getName();

    AccessoryType getType();

    int getBonusAttackSpeed();
    int getBonusDefense();
    int getBonusMagicDamage();
    int getBonusMana();
    int getBonusHP();

    enum AccessoryType {
        NECKLACE,
        CLOAK,
        BELT,
        GAUNTLET
    }
}