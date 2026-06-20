import javax.swing.JOptionPane;

public class Exercicio04 {
    public static void main(String[] args) {
        /* O que deve ser feito:
   - Solicitar com JOptionPane o nome de um aluno.
   - Solicitar com JOptionPane o nome de um livro emprestado.
   - Solicitar com JOptionPane a quantidade de dias que o livro ficará emprestado.
   - Converter a quantidade de dias para int.
   - Calcular a data aproximada de devolução considerando apenas a quantidade de dias informada.
   - Apresentar em uma mensagem:
     a) nome do aluno
     b) nome do livro
     c) quantidade de dias de empréstimo
     d) mensagem informando que o empréstimo foi registrado */
        String nomeAluno =JOptionPane.showInputDialog("digite o nome do aluno:");
        String nomeLivro = JOptionPane.showInputDialog("nome do livro que foi pego emprestado");
        int aluguelLivro = Integer.parseInt(JOptionPane.showInputDialog("Quantos dia o livro ficara com o aluno?"));
        
        System.out.println("Aluno: " + nomeAluno);
        System.out.println("Livro: " + nomeLivro);
        System.out.println("Dias de empréstimo: " + aluguelLivro);

    }
}
