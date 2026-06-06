import javax.swing.JOptionPane;

public class Exemplo09Switch {
    public void executar(){
        exemploEscolha();
    }

    private void exemploEscolha(){
        int numero1 = Integer.parseInt(JOptionPane.showInputDialog("digite o numero 1");
        int numero2 = Integer.parseInt(JOptionPane.showInputDialog("digite o numero 2");
        int opcao = Integer.parseInt(JOptionPane.showInputDialog("""
        1-somar
        2-subtrair
        3-multiplicar
        4-dividir
    """);

    switch (opcao) {
        case 1:JOptionPane.showMessageDialog(null, "Resultado"+(numero1 + numero2 )
        );
            
            break;
            case 2:JOptionPane.showMessageDialog(null, "Resultado"+(numero1 + numero2 )
        );
            
            break;
            case 3:JOptionPane.showMessageDialog(null, "Resultado"+(numero1 + numero2 )
        );
            
            break;
            case 4:JOptionPane.showMessageDialog(null, "Resultado"+(numero1 + numero2 )
        );
            
            break;
    }
    }
}
