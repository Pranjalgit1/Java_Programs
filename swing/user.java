
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class user {
    public static void main(String[] args) {
        JFrame frame = new JFrame("User management ");
        frame.setSize(500,500);
        frame.setLayout(new GridLayout(6, 2, 10, 10));
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JLabel result = new JLabel();


        JButton insertbtn = new JButton("Insert");
        JButton updatebtn = new JButton("Update");
        JButton deletebtn = new JButton("Delete");
        JButton viewBtn = new JButton("View records ");

        frame.add(new JLabel("ID : "));
        frame.add(idField);
        frame.add(new JLabel("Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Email:"));
        frame.add(emailField);

        
        frame.add(insertbtn);
        frame.add(updatebtn);
        frame.add(deletebtn);
        frame.add(viewBtn);
    }
}
