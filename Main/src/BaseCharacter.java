public abstract class BaseCharacter implements Character {
    protected int hp;
    protected int maxHP;

    protected int mana;
    protected int maxMana;

    protected int level;
    protected double runSpeed;
    protected double baseAttackSpeed;

    protected Weapon weapon;
    protected Shield shield;

    protected Accessory necklace;
    protected Accessory cloak;
    protected Accessory belt;
    protected Accessory gauntlet;

    public BaseCharacter(int hp, int mana, int level, double runSpeed) {
        this(hp, mana, level, runSpeed, 10.0);
    }

    public BaseCharacter(int hp, int mana, int level, double runSpeed, double attackSpeed) {
        this.hp = hp;
        this.maxHP = hp;
        this.mana = mana;
        this.maxMana = mana;
        this.level = level;
        this.runSpeed = runSpeed;
        this.baseAttackSpeed = attackSpeed;
        this.weapon = null;
        this.shield = null;
        this.necklace = null;
        this.cloak = null;
        this.belt = null;
        this.gauntlet = null;
    }

    @Override
    public int getHP() {
        return hp;
    }

    @Override
    public int getMaxHP() {
        int result = maxHP;

        if (necklace != null) {
            result += necklace.getBonusHP();
        }
        if (cloak != null) {
            result += cloak.getBonusHP();
        }
        if (belt != null) {
            result += belt.getBonusHP();
        }
        if (gauntlet != null) {
            result += gauntlet.getBonusHP();
        }

        return result;
    }

    @Override
    public int getMana() {
        return mana;
    }

    @Override
    public int getMaxMana() {
        int result = maxMana;

        if (necklace != null) {
            result += necklace.getBonusMana();
        }
        if (cloak != null) {
            result += cloak.getBonusMana();
        }
        if (belt != null) {
            result += belt.getBonusMana();
        }
        if (gauntlet != null) {
            result += gauntlet.getBonusMana();
        }
        if (weapon instanceof Wand) {
            Wand wand = (Wand) weapon;
            result += wand.getBonusMana();
        }

        return result;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public double getRunSpeed() {
        return runSpeed;
    }
    @Override
    public double getAttackSpeed() {
        double result = baseAttackSpeed;

        if (necklace != null) {
            result += necklace.getBonusAttackSpeed();
        }
        if (cloak != null) {
            result += cloak.getBonusAttackSpeed();
        }
        if (belt != null) {
            result += belt.getBonusAttackSpeed();
        }
        if (gauntlet != null) {
            result += gauntlet.getBonusAttackSpeed();
        }
        if (weapon != null) {
            result -= weapon.getSpeedDecrease();
        }

        return Math.max(0.0, result);
    }

    @Override
    public void attack(Character target) {
        int damage = 5;

        if (weapon != null) {
            damage = weapon.getDamage();
        }

        target.takeDamage(damage);
    }

    @Override
    public void takeDamage(int damage) {
        int defense = 0;

        if (necklace != null) {
            defense += necklace.getBonusDefense();
        }
        if (cloak != null) {
            defense += cloak.getBonusDefense();
        }
        if (belt != null) {
            defense += belt.getBonusDefense();
        }
        if (gauntlet != null) {
            defense += gauntlet.getBonusDefense();
        }

        if (shield != null) {
            defense += shield.getDefense();
        }

        int actualDamage = damage - defense;

        if (actualDamage < 0) {
            actualDamage = 0;
        }

        hp -= actualDamage;

        if (hp < 0) {
            hp = 0;
        }
    }

    @Override
    public void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    @Override
    public void unequipWeapon() {
        weapon = null;
    }

    @Override
    public void equipShield(Shield shield) {
        this.shield = shield;
    }

    @Override
    public void unequipShield() {
        shield = null;
    }

    @Override
    public void equipAccessory(Accessory accessory) {
        if (accessory == null) {
            System.out.println("ไม่พบเครื่องประดับ");
            return;
        }

        switch (accessory.getType()) {
            case NECKLACE:
                necklace = accessory;
                break;

            case CLOAK:
                cloak = accessory;
                break;

            case BELT:
                belt = accessory;
                break;

            case GAUNTLET:
                gauntlet = accessory;
                break;
        }
    }

    @Override
    public void unequipAccessory(Accessory.AccessoryType type) {
        if (type == null) {
            return;
        }

        switch (type) {
            case NECKLACE:
                necklace = null;
                break;

            case CLOAK:
                cloak = null;
                break;

            case BELT:
                belt = null;
                break;

            case GAUNTLET:
                gauntlet = null;
                break;
        }
    }
    @Override
    public String getInfo() {
        String weaponName = "ไม่มี";

        if (weapon != null) {
            weaponName = weapon.getName();
        }

        String shieldName = "ไม่มี";

        if (shield != null) {
            shieldName = shield.getName();
        }

        return  "\n============================="
                + "\nClass : " + getClass().getSimpleName()
                + "\nHP : " + getHP() + "/" + getMaxHP()
                + "\nMana : " + getMana() + "/" + getMaxMana()
                + "\nLevel : " + getLevel()
                + "\nRun speed : " + getRunSpeed()
                + "\nAttack speed : " + getAttackSpeed()
                + "\nShield : " + shieldName
                + "\nWeapon : " + weaponName
                + "\nAccessories"
                + "\nNecklace : " + getAccessoryName(necklace)
                + "\nCloak : " + getAccessoryName(cloak)
                + "\nBelt : " + getAccessoryName(belt)
                + "\nGauntlet : " + getAccessoryName(gauntlet)
                + "\n=============================";
    }

    private String getAccessoryName(Accessory accessory) {
        if (accessory == null) {
            return "ไม่มี";
        }

        return accessory.getName();
    }

    protected int getBonusMagicDamage() {
        int result = 0;

        if (necklace != null) {
            result += necklace.getBonusMagicDamage();
        }
        if (cloak != null) {
            result += cloak.getBonusMagicDamage();
        }
        if (belt != null) {
            result += belt.getBonusMagicDamage();
        }
        if (gauntlet != null) {
            result += gauntlet.getBonusMagicDamage();
        }

        return result;
    }
}