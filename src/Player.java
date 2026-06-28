import java.util.ArrayList;

public class Player extends GameCharacter {

    private String playerName;
    private int age;

    ArrayList<Tool> tools;

    public Player(String playerName, int age) {
        this.playerName = playerName;
        this.age = age;
    }

    public void addTool(Tool tool) {
        if (tools == null) {
            tools = new ArrayList<>();
        }
        tools.add(tool);
    }

    public void printTools() {
        for (Tool tool : tools) {
            System.out.println(tool);
        }
    }

    public void refillTool() {
        for (Tool tool : tools) {
            tool.refill();
        }
    }

    public String getPlayerName() {
        return playerName;
    }

    private void setPlayerName(String name) {
        this.playerName = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public int getAttackPoint(Attack attack) {
        int attackPoint = attack.calculateAttackPoints(StaticMethods.generateRandomNumber(1, 10));
        return attackPoint;
    }

}
