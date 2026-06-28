public class Sword extends Tool {

    private static final int INITIAL_HEIGHT = 100;
    private int height;

    public Sword() {
        super(30, 100);
        this.height = INITIAL_HEIGHT;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public void refill() {
        this.height = INITIAL_HEIGHT;
        System.out.println("Sword refilled");
    }

}
