
import javax.swing.*;

public class Game {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ship Test");
        GamePanel panel = new GamePanel();

        frame.setSize(1900, 1200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.setVisible(true);
    }
}
