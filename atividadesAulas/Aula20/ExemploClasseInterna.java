import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ExemploClasseInterna extends JFrame{
    
    public ExemploClasseInterna() {

        setTitle("Classe Interna");
        setSize(300, 200);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton botao = new JButton("Clique!");
        botao.setBounds(80, 60, 120, 30);

        //associando a um evento
        botao.addActionListener(new EventoBotao());

        add(botao);
        setVisible(true);

    }

    class EventoBotao implements ActionListener {

        public void actionPerformed(ActionEvent e) {

            JOptionPane.showMessageDialog(
                null,
                "Botão Clicado!"
            );

        }

    }

    public static void main(String[] args) {
        new ExemploClasseInterna();
    }

}