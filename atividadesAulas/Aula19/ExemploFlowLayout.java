import javax.swing.*;
import java.awt.*;

public class ExemploFlowLayout extends JFrame {
    
    //Construtor
    public ExemploFlowLayout() {

        setTitle("Exemplo FlowLayout");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //FlowLayout centralizado
        setLayout(new FlowLayout(FlowLayout.CENTER));

        JButton btn1 = new JButton("Botao 1");
        JButton btn2 = new JButton("Botao 2");
        JButton btn3 = new JButton("Botao 3");
        JButton btn4 = new JButton("Botao 4");
        JButton btn5 = new JButton("Botao 5");

        add(btn1);
        add(btn2);
        add(btn3);
        add(btn4);
        add(btn5);

        setVisible(true);
    }

    public static void main(String[] args) {
        new ExemploFlowLayout();
    }


}
