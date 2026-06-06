import javax.swing.JOptionPane;

public class Exemplo06 {
    

public void executar (){
    pegarCaracterDaString();

}


    
    private void verificarTerminaCom(){
        String empresa = "Batatinha do Lorenzo S.A.";

        String tipoEmpresa = "";

        if(empresa.endsWith("LTDA") == true){
            tipoEmpresa = "Limitada";
        }else if(empresa.endsWith("S.A.")){
            tipoEmpresa = "Sociedade Anonima";
        }else {
            tipoEmpresa = "MEI";
        }
        JOptionPane.showMessageDialog(null, "Empresa: " + tipoEmpresa);
    }
 private void tamanho(){
    String login = "joao_silva";
    if (login.length()>=20 ) {
        JOptionPane.showConfirmDialog(null, "nome da empresa deve conter 20 caracteres");
        
    }

 }
 private void contemTexto(){
    String mensagem = "joao Silva e Souza";


 }
 private void exemploComparaçao(){
    String login = "abacate";
    if (login.equals("ABACATE")){
        JOptionPane.showMessageDialog(null," É ABACATE");
    }else {
        JOptionPane.showMessageDialog(null,"Não é ABACATE");
    }
    if (login.equalsIgnoreCase("ABACATE")) {
        JOptionPane.showMessageDialog(null, );
        
    }

 }
 private void descobrirCaracter(){
    char caracter='B';
    int codigoAscii = (int)caracter;
    JOptionPane.shoWMensageDialog(null,"caracter"+ caracter+"\nCodigo ascii");
 }
 private dividier{
    string[] partes = palavra Composta..split(-);
    

 }
 privatevoid pegarParteString(){
    String palavraCompsta=
 }

}
