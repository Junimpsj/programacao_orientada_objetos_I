import javax.swing.*;
import java.awt.*;

public class ExemploPanelBorder extends JFrame {

    public ExemploPanelBorder() {

        setTitle("BorderLayout com JPanel");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        //painel sul
        JPanel painelSul = new JPanel();
        painelSul.add(new JButton("Novo"));
        painelSul.add(new JButton("Salvar"));

        //painel centro
        JPanel painelCentro = new JPanel();
        painelCentro.add(new JLabel("Nome: "));
        painelCentro.add(new JTextField(15));

        //adiciona os paineis
        add(painelSul, BorderLayout.SOUTH);
        add(painelCentro, BorderLayout.CENTER);

        setVisible(true);

    }

    public static void main(String[] args) {
        new ExemploPanelBorder();
    }

}