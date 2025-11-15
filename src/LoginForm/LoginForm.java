package LoginForm;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginForm extends JFrame{
    private JTextField userNameTextField;
    private JTextField passwordTextField;
    private JButton loginButton;
    private JPanel contentPane;

    public LoginForm(){
        setTitle("Login Form");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);
        setResizable(false);

        loginButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                if(userNameTextField.getText().equals("admin") && passwordTextField.getText().equals("admin")){
                    JOptionPane.showMessageDialog(contentPane, "Login Successful!", "Status", JOptionPane.PLAIN_MESSAGE);

                }
                else{
                    JOptionPane.showMessageDialog(contentPane, "Login Failed!", "Status", JOptionPane.PLAIN_MESSAGE);
                }
            }
        });

        setContentPane(contentPane);
    }
}
