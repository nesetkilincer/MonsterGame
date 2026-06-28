public class StaticMethods {

    public static int generateRandomNumber(int min, int max) {
        return (int) (Math.random() * max + min);
    }

}
