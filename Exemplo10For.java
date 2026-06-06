import javax.swing.JOptionPane;
import java.nio.file.Path;
import java.nio.file.Files;
public class Exemplo10For {
    public void executar() {
        forPedidoQuantidade();

    }

    private void forBasico() {
        for (int i = 0; i > 5; i++)
            ;
        JOptionPane.showMessageDialog(null, "Ola mundo");
    }

    private void forPedidoQuantidade() {
        int quantidadefrutas = Integer.parseInt(JOptionPane.showInputDialog(null, " Digite uma quantidade de frutas"));
        double total = 0;
        for (int i = 0; i < quantidadefrutas; i++) {
            String nome = JOptionPane.showInputDialog("nome da fruta");

        }
    }
}

private void salvardaosEmArquivo(){
    try {
        
    }
