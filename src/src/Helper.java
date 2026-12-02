public class Helper {
    public static int chooseRandom(int low, int high, int multiple){
        int bottom = low/multiple;
        int top = high/multiple;
        return (int)(Math.random()*(top-bottom)+bottom)*multiple;
    }
}