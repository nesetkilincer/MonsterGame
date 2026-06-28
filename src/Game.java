import java.util.Scanner;

public class Game {

    public static final int FULL_HEALTH = 100;

    private Player player1;
    private Monster monster1;

    public void startGame() {

        System.out.println("\n" + "---------------- Welcome to the Monster Game! ------------------" + "\n");

        buildPlayer();
        buildMonster();
        printHealth();
        do {
            fight();
            resetHealths();
        } while (continueChoiced());

    }

    private void resetHealths() {
        player1.resetHealth();
        monster1.resetHealth();
    }

    private void fight() {
        int round = 1;
        while (monster1.isAlive() && player1.isAlive()) {

            System.out.println("ROUND: " + round);

            monster1.decreaseHealth(player1.getAttackPoint(new NormalAttack())); // this is the attack of player
            System.out.print(
                    player1.getPlayerName() + " attacked! " + monster1.getMonsterType() + " health: "
                            + monster1.getHealth() + " ----X---- ");
            if (!monster1.isAlive()) {
                System.out.println(
                        "Congratulations! " + player1.getPlayerName() + " you defeated the " + monster1.getMonsterType()
                                + "!");
                break;
            }
            Attack attack = new NormalAttack();
            if (round == 5) {
                System.out.println("SUPER ATTACK");
                attack = new SuperAttack();
            } else if (round == 15) {
                System.out.println("EXTREME ATTACK");
                attack = new ExtremeAttack();
            }
            player1.decreaseHealth(monster1.getAttackPoint(attack)); // this is the attack of monster
            System.out.println(monster1.getMonsterType() + " attacked! " + player1.getPlayerName() + " health: "
                    + player1.getHealth());
            if (!player1.isAlive()) {
                System.out.println("Game Over! The " + monster1.getMonsterType() + " defeated you!");
                break;
            }
            round++;
        }
    }

    private void printHealth() {
        System.out.println("Monster health : " + monster1.getHealth() + " ------- "
                + " Player health: " + player1.getHealth() + "\n");
    }

    private int readPlayerAge() {
        System.out.println("Enter your age: ");
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
        return age;
    }

    private String readPlayerName() {
        System.out.println("Enter your name: ");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        return name;
    }

    private void buildPlayer() {
        int age = readPlayerAge();
        String name = readPlayerName();
        player1 = new Player(name, age);
    }

    private void buildMonster() {
        monster1 = new Monster("dragon");
    }

    private boolean continueChoiced() {
        System.out.println("Wanna play again? (yes/no)");
        Scanner scanner = new Scanner(System.in);
        String answer = scanner.nextLine();
        if (answer.trim().toLowerCase().equals("yes")) {
            return true;
        } else {
            return false;
        }
    }

}