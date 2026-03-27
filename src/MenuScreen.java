import javax.swing.*;

public class MenuScreen extends JPanel implements java.awt.event.ActionListener {
    JButton playButton = new JButton("PLAY");
    JFrame frame;

    public MenuScreen(JFrame frame) {
        this.frame = frame;
        setLayout(null);
        setBackground(new java.awt.Color(18,18,28));
        playButton.setBounds(190,180,140,50);
        styleButton(playButton);
        playButton.addActionListener(this);
        add(playButton);
    }

    void styleButton(JButton btn) {
        btn.setFocusPainted(false);
        btn.setBackground(new java.awt.Color(90,70,200));
        btn.setForeground(java.awt.Color.WHITE);
        btn.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD,14));
        btn.setBorder(javax.swing.BorderFactory.createEmptyBorder());
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        PlayerInfo.resetUsedNames();
        PlayerInfo p1=null, p2=null;

        while(p1==null){
            String name1 = JOptionPane.showInputDialog(frame,"Player 1 Name:");
            try{ p1=new PlayerInfo(name1);}
            catch(IllegalArgumentException ex){ JOptionPane.showMessageDialog(frame,ex.getMessage()); }
        }
        while(p2==null){
            String name2 = JOptionPane.showInputDialog(frame,"Player 2 Name:");
            try{ p2=new PlayerInfo(name2);}
            catch(IllegalArgumentException ex){ JOptionPane.showMessageDialog(frame,ex.getMessage()); }
        }

        frame.setContentPane(new GameBoard(p1,p2));
        frame.revalidate();
    }
}