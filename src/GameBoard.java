import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GameBoard extends JPanel implements ActionListener {
    PlayerInfo p1, p2;
    boolean p1Turn = true;
    JButton attackButton = new JButton("ATTACK");
    JLabel turnLabel;
    Random rand = new Random();
    int dmgX,dmgY,dmgValue;
    boolean showEffect = false;
    int flashAlpha = 0;

    public GameBoard(PlayerInfo p1, PlayerInfo p2) {
        this.p1 = p1;
        this.p2 = p2;

        setLayout(null);
        setBackground(new Color(15,15,25));

        turnLabel = new JLabel(p1.getName() + " TURN", SwingConstants.CENTER);
        turnLabel.setBounds(150,20,220,30);
        turnLabel.setForeground(Color.WHITE);
        add(turnLabel);

        attackButton.setBounds(180,360,150,45);
        styleButton(attackButton);
        attackButton.addActionListener(this);
        add(attackButton);
    }

    void styleButton(JButton btn) {
        btn.setFocusPainted(false);
        btn.setBackground(new Color(90,70,200));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD,14));
        btn.setBorder(BorderFactory.createEmptyBorder());
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setPaint(new GradientPaint(0,0,new Color(20,20,35),0,getHeight(),new Color(10,10,20)));
        g2.fillRect(0,0,getWidth(),getHeight());

        drawPlayer(g2,p1,70,140,new Color(80,120,255));
        drawPlayer(g2,p2,330,140,new Color(255,80,80));

        if(showEffect) {
            g2.setColor(Color.YELLOW);
            g2.fillOval(dmgX,dmgY,50,50);
            g2.setColor(Color.RED);
            g2.drawString("-"+dmgValue,dmgX+10,dmgY);
        }

        if(flashAlpha>0) {
            g2.setColor(new Color(255,255,255,flashAlpha));
            g2.fillRect(0,0,getWidth(),getHeight());
        }
    }

    void drawPlayer(Graphics2D g2, PlayerInfo p, int x,int y,Color c) {
        g2.setColor(new Color(30,30,45));
        g2.fillRoundRect(x,y,120,120,20,20);

        g2.setColor(c);
        g2.fillRoundRect(x+10,y+20,100,60,15,15);

        g2.setColor(Color.GREEN);
        g2.fillRoundRect(x+10,y+90,Math.min(p.getHP(),100),10,10,10);

        g2.setColor(Color.WHITE);
        g2.drawString(p.getName(),x+20,y+15);
        g2.drawString("HP: "+p.getHP(),x+20,y+110);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        AttackBase attack = switch(rand.nextInt(3)) {
            case 0 -> new NormalAttack();
            case 1 -> new FireAttack();
            default -> new CriticalAttack();
        };

        int damage;
        if(p1Turn) {
            damage = attack.getDamage(rand);
            p2.takeDamage(damage);
            dmgX=350; dmgY=150;
            turnLabel.setText(p2.getName()+" TURN");
        } else {
            damage = attack.getDamage(rand);
            p1.takeDamage(damage);
            dmgX=90; dmgY=150;
            turnLabel.setText(p1.getName()+" TURN");
        }

        dmgValue = damage;
        showEffect=true;
        flashAlpha=120;
        repaint();

        new Timer(120, ev->{ showEffect=false; flashAlpha=0; repaint(); }).start();

        p1Turn = !p1Turn;

        if(p1.getHP()<=0 || p2.getHP()<=0) {
            String winner = (p1.getHP()<=0)? p2.getName():p1.getName();
            JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            topFrame.setContentPane(new WinScreen(topFrame,winner));
            topFrame.revalidate();
        }
    }
}