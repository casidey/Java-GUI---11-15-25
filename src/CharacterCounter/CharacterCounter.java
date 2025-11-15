package CharacterCounter;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CharacterCounter extends JFrame{
    private JTextArea messageTextArea;
    private JTextField characterTextField;
    private JButton countButton;
    private JPanel contentPane;
    private JLabel countLabel;
    private JLabel characterCount;


    public CharacterCounter(){
        setTitle("Character Counter");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);
        setResizable(false);


        countButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                int count = 0;

                String text = messageTextArea.getText();

                for(int x = 0; x < text.length(); x++){
                    if(text.charAt(x) ==  characterTextField.getText().charAt(0)){
                        count++;
                    }
                }

                characterCount.setText(count + "");
            }
        });

        setContentPane(contentPane);
    }
}
