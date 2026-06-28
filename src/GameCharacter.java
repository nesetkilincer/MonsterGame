
public abstract class GameCharacter {

    private int health;

    public GameCharacter() {
        setHealth(Game.FULL_HEALTH);
    }

    public int getHealth() {
        return health;
    }

    private void setHealth(int h) {
        if (h < 0) {
            h = 0;
        } else if (h > Game.FULL_HEALTH) {
            throw new IllegalArgumentException("health must be smaller than" + Game.FULL_HEALTH);
        }
        this.health = h;
    }

    public void resetHealth() {
        health = Game.FULL_HEALTH;
    }

    public boolean isAlive() {
        if (health > 0) {
            return true;
        } else {
            return false;
        }
    }

    public void decreaseHealth(int points) {
        setHealth(health - points);
    }

    public abstract int getAttackPoint(Attack attack);

}
