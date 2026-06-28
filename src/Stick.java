public class Stick extends Tool {

    private static final int INITIAL_DURABILITY = 50;
    private int durability;

    public Stick() {
        super(5, 10);
        this.durability = INITIAL_DURABILITY;
    }

    public int getDurability() {
        return durability;
    }

    public void setDurability(int durability) {
        this.durability = durability;
    }

    @Override
    public void refill() {
        this.durability = INITIAL_DURABILITY;
        System.out.println("stick refilled");
    }
}
