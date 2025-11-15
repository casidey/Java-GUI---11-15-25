package CharacterRemover;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;



public class CharacterRemover extends JFrame{
    private JPanel contentPane;
    private JLabel textLabel;
    private JCheckBox vowelCheckbox;
    private JButton removeButton;
    private JCheckBox consonantCheckbox;
    private JCheckBox numberCheckbox;
    private JButton restoreButton;
    private String result;
    private final String originalText = textLabel.getText();




    public CharacterRemover(){
        setTitle("Character Remover");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 300);
        setResizable(false);


        removeButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                textLabel.setText(result);
            }
        });

        restoreButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                result = "";
                textLabel.setText(originalText);
            }
        });


        vowelCheckbox.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){

                if (vowelCheckbox.isSelected()) {
                    System.out.println("1");
                    helper();
                }
            }
        });

        consonantCheckbox.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){

                if(consonantCheckbox.isSelected()){
                    System.out.println("2");
                    helper();
                }
            }
        });

        numberCheckbox.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                helper();
            }
        });

        setContentPane(contentPane);
    }
    private void helper(){
        String text = textLabel.getText();
        result = "";
        for(int x = 0; x < text.length(); x++){
            char c = text.charAt(x);

            if((vowelCheckbox.isSelected() && consonantCheckbox.isSelected()) && Character.isAlphabetic(c)){
                continue;
            }

            if(vowelCheckbox.isSelected()){
                if(c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
                    continue;
                }
            }

            if(consonantCheckbox.isSelected()){
                if(c >= 'A' && c <= 'Z' && c != 'A' &&  c != 'E' && c != 'I' && c != 'O' && c != 'U' && !Character.isDigit(c)) {
                    continue;
                }
            }


            if(numberCheckbox.isSelected()){
                if(Character.isDigit(c)) {
                    continue;
                }
            }

            result += c;
        }


    }


}
