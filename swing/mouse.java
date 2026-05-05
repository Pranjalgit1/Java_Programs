

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class mouse {
   public static void main(String[] args) {
    JFrame frame = new JFrame("Mouse Listener Demo ");
    frame.setSize(500,500);
    frame.setLayout(new BorderLayout());
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JLabel label = new JLabel("Click anywhere on panel " ) ;
    JPanel panel  = new JPanel();
    panel.setBackground(Color.LIGHT_GRAY);

  frame.add(label, BorderLayout.NORTH);
    frame.add(panel, BorderLayout.CENTER);

    panel.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent e){
            if(e.getClickCount() == 2){
                label.setText("Click anywhere");
            }else{
                label.setText("Clicked at , x : " + e.getX() + " y : " + e.getY());
            }
        }

        public void mouseEntered(MouseEvent e){
            panel.setBackground(Color.GREEN);
            label.setText("mouse entered ");
        }
        public void mouseExited(MouseEvent e){
            panel.setBackground(Color.LIGHT_GRAY);
            label.setText("Mouse exited ");
        }
    });
    
    frame.setVisible(true);
   }
}
