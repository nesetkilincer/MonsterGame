public class Gun extends Tool {

    private static final int INITIAL_MISSILECOUNT = 300;
    private int missileCount;

    public Gun() {
        super(200, 500);
        this.missileCount = INITIAL_MISSILECOUNT;
    }

    public int getMissileCount() {
        return missileCount;
    }

    public void setMissileCount(int missileCount) {
        this.missileCount = missileCount;
    }

    @Override
    public void refill() {
        this.missileCount = INITIAL_MISSILECOUNT;
        System.out.println("Gun refiiled");
    }

}
