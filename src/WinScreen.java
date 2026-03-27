import javax.swing.*;
import java.awt.*;

public class WinScreen extends JPanel {
    public WinScreen(JFrame frame,String winner){
        setLayout(null);
        setBackground(new Color(10,10,20));

        JLabel winText = new JLabel("🏆 "+winner+" WINS!",SwingConstants.CENTER);
        winText.setBounds(60,120,400,60);
        winText.setForeground(Color.YELLOW);
        winText.setFont(new Font("Segoe UI",Font.BOLD,28));
        add(winText);

        JButton again = new JButton("PLAY AGAIN");
        again.setBounds(170,220,160,45);
        styleButton(again);
        add(again);

        JButton exit = new JButton("EXIT");
        exit.setBounds(170,280,160,45);
        styleButton(exit);
        add(exit);

        again.addActionListener(e->{ frame.setContentPane(new MenuScreen(frame)); frame.revalidate(); });
        exit.addActionListener(e->System.exit(0));
    }

    void styleButton(JButton btn){
        btn.setFocusPainted(false);
        btn.setBackground(new Color(90,70,200));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI",Font.BOLD,14));
        btn.setBorder(BorderFactory.createEmptyBorder());
    }
}