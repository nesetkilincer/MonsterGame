
public class App {

    public static void main(String[] args) throws Exception {

        Game game = new Game();
        game.startGame();

        Player player = new Player("neset", 33);
        player.addTool(new Stick());
        player.addTool(new Stick());
        player.addTool(new Sword());
        player.addTool(new Gun());
        player.printTools();
        player.refillTool();
        System.out.println(player.tools.size());
        // player.addTool(new Tool); // cannot generate object from abstract class

    }

}
