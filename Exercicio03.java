public class Exercicio03 {
    public static void main(String[] args) {
        /*O que deve ser feito:
   - Criar uma variável String para o nome de um evento.
   - Criar uma variável int para a quantidade de ingressos disponíveis.
   - Criar uma variável int para a quantidade de ingressos vendidos.
   - Calcular quantos ingressos ainda restam.
   - Apresentar no console:
     a) nome do evento
     b) quantidade disponível inicialmente
     c) quantidade vendida
     d) quantidade restante */
     String festaJunina = "Festa Junina 2026";
     int ingressosDisponiveis = 200;
     int ingressosVendidos = 147;
     int  ingressosRestantes = ingressosDisponiveis - ingressosVendidos;

     System.out.println("Evento"+ festaJunina);
     System.out.println("Quantidade inicial:"+ ingressosDisponiveis);
     System.out.println("ingresso restante"+ ingressosRestantes);
     System.out.println("Ingressos vendidos :" + ingressosVendidos);
     
    }
}
