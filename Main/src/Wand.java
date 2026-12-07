public class Wand implements Weapon {
    private String name;
    private int level;
    private int damage;
    private double speedDecrease;

    public Wand(String name, int level, int damage, double speedDecrease) {
        this.name = name;
        this.level = level;
        this.damage = damage;
        this.speedDecrease = speedDecrease;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public int getDamage() {
        return damage;
    }

    @Override
    public double getSpeedDecrease() {
        return speedDecrease;
    }

    @Override
    public void levelUp() {
        level++;
        damage += 5;
    }
}