import javax.swing.*;
import java.awt.*;

public class ExemploGridLayout extends JFrame{

    public ExemploGridLayout() {

        setTitle("Exemplo GridLayout");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        //===== WEST =====
        JPanel painelWest = new JPanel(new GridLayout(6, 1, 5 ,5));

        painelWest.add(new JLabel("Nome:"));
        painelWest.add(new JLabel("E-mail:"));
        painelWest.add(new JLabel("Telefone:"));
        painelWest.add(new JLabel("Idade:"));
        painelWest.add(new JLabel("Profissão:"));
        painelWest.add(new JLabel("Idioma:"));


        //==== CENTER =====
        JPanel painelCenter = new JPanel(new GridLayout(6, 1, 5, 5));

        painelCenter.add(new JTextField(14));
        painelCenter.add(new JTextField(14));
        painelCenter.add(new JTextField(14));
        painelCenter.add(new JTextField(5)); // isso é um texto pois como o TextField está dentro de um GridLayout, ele força todos os componentes a terem o mesmo tamanho visual

        setVisible(true);

        //tem que adequar esse código ainda pra funcionar, está como do slide mas não está com a estrutura 100%
    }

    public static void main(String[] args) {
        new ExemploGridLayout();
    }
    
}