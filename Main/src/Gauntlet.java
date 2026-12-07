public class Gauntlet implements Accessory {
    private String name;
    private int bonusAttackSpeed;
    private int bonusDefense;
    private int bonusMagicDamage;
    private int bonusMana;
    private int bonusHP;

    public Gauntlet(
            String name,
            int bonusAttackSpeed,
            int bonusDefense,
            int bonusMagicDamage,
            int bonusMana,
            int bonusHP) {
        this.name = name;
        this.bonusAttackSpeed = bonusAttackSpeed;
        this.bonusDefense = bonusDefense;
        this.bonusMagicDamage = bonusMagicDamage;
        this.bonusMana = bonusMana;
        this.bonusHP = bonusHP;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public AccessoryType getType() {
        return AccessoryType.GAUNTLET;
    }

    @Override
    public int getBonusAttackSpeed() {
        return bonusAttackSpeed;
    }

    @Override
    public int getBonusDefense() {
        return bonusDefense;
    }

    @Override
    public int getBonusMagicDamage() {
        return bonusMagicDamage;
    }

    @Override
    public int getBonusMana() {
        return bonusMana;
    }

    @Override
    public int getBonusHP() {
        return bonusHP;
    }
}