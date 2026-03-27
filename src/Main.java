import javax.swing.*;

public class Main {
    public static void main(String[] args){
        JFrame frame = new JFrame("Turn-Based 2D Game");
        frame.setSize(520,460);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setContentPane(new MenuScreen(frame));
        frame.setVisible(true);
    }
}
