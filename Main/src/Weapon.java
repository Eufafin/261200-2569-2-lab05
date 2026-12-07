public interface Weapon {
    int getLevel();
    int getDamage();
    double getSpeedDecrease();
    String getName();

    void levelUp();
}