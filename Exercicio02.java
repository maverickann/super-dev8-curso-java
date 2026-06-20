public class Exercicio02 {
    public static void main(String[] args) {
        /* Criar uma classe chamada Exercicio02.
   Criar o método main.

   O que deve ser feito:
   - Criar uma variável String para armazenar o título de um livro.
   - Criar uma variável String para armazenar o nome do autor.
   - Criar uma variável int para armazenar a quantidade de páginas.
   - Criar uma variável double para armazenar a avaliação do livro.
   - Criar uma variável boolean para informar se o livro já foi lido.
   - Criar uma variável char para armazenar a classificação do livro.
   - Apresentar todas as informações no console.
 */

        String tituloLivro = "devoradores de estrelas";
        String nomeAutor =  "Andy Weir";
        int paginas  = 200;
        double  avaliacaoCriticos = 4.5;
        boolean  leituraLivro = true;
        char classificacaoLivro =18;

 System.out.println("Título: " + tituloLivro);
        System.out.println("Autor: " + nomeAutor);
        System.out.println("Páginas: " + paginas);
        System.out.println("Avaliação: " + avaliacaoCriticos);
        System.out.println("Já leu o livro? " + leituraLivro);
        System.out.println("Classificação: " + classificacaoLivro + " anos");
    }
}
