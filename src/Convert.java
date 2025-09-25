//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Convert {
    public static void main(String[] args) {
        int seconds = 375;
        final int RATE = 60;
        int minutes = seconds / RATE;
        int remainingSeconds = seconds % RATE;
        System.out.println(seconds + " seconds will  give you " + minutes + " minutes and " + remainingSeconds + " seconds");


    }
}