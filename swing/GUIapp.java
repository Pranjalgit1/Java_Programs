
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUIapp extends JFrame {
    JTextField inputField;
    JTextArea outputArea;
    GUIapp() {
        JFrame frame = new JFrame("String opearitons ");
        frame.setSize(500,400);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //input area 
        JLabel label = new JLabel("Enter String: ");
        JTextField textField = new JTextField(30);

        //result
        JLabel resultLabel = new JLabel("Result : ");

        //buttons 
        JButton lenbtn = new JButton("length ");
        JButton upperbtn = new JButton("uppercase");
        JButton lowerBtn = new JButton("Lower");
        JButton reverseBtn = new JButton("Reverse");
        JButton palindromeBtn = new JButton("Palindrome");

        //add to frame
        frame.add(label);
        frame.add(textField);
        
        frame.add(lenbtn);
        frame.add(upperbtn);
        frame.add(lowerBtn);
        frame.add(reverseBtn);
        frame.add(palindromeBtn);
        frame.add(resultLabel);


        // Event Handling

        lenbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String str = textField.getText();
                resultLabel.setText("Result: Length = " + str.length());
            }
        });

        upperbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String str = textField.getText();
                resultLabel.setText("Upper case String is : " + str.toUpperCase());
            }
        });

          lowerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String str = textField.getText();
                resultLabel.setText("Result: " + str.toLowerCase());
            }
        });

        reverseBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String str = textField.getText();
                resultLabel.setText(" reversed string : " + new StringBuilder(str).reverse().toString());
            }
        });

        palindromeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String str = textField.getText();
                int start = 0;
                int end = str.length()-1;
                while(start < end){
                    if(str.charAt(start) != str.charAt(end)){
                        resultLabel.setText("Not palindrome");
                        return;
                    }
                    start++;
                    end--;
                }
                resultLabel.setText("yes Palindrome");

            }
        });


        frame.setVisible(true);
    }
    public static void main(String[] args) {
        new GUIapp();
    }
}