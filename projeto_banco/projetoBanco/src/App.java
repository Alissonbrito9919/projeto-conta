import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
     
        //Variáveis
        String nome = "Anderson";
        String tipo = "Conta-Corrente";
        double saldo = 1589.38;
        int opcao = 0 ;

        System.out.println("*********************************************");
        System.out.println("\nCliente: " + nome);
        System.out.println("Tipo Conta: " + tipo);
        System.out.println("Saldo Atual: " + saldo);
        System.out.println("\n**********************************************");

        String menu = """
                **Digite a opção**
                1- Consulta Saldo
                2- Transferir via PIX
                3- Depósito via PIX
                4- Sair

                """;
        Scanner leitura = new Scanner(System.in);        
        
        while(opcao != 4){
            System.out.println(menu);
            opcao = leitura.nextInt();

            if(opcao == 1){
                System.out.println("O saldo atualizado:" + saldo);
            }else if (opcao == 2){
                System.out.println("Quanto vai transferir:");
                double valor = leitura.nextDouble();
                if (valor > saldo){
                    System.out.println("Saldo insuficiente");
                }else{
                    saldo = saldo - valor ;
                    System.out.println("Transferência realizada com sucesso!");
                }
            }else if (opcao == 3){
                System.out.println("Quanto vai depósitar:");
                double valor = leitura.nextDouble();
                saldo = saldo + valor ; 
                System.out.println("Despósito realizado com sucesso!");
            }else if (opcao !=4){
                System.out.println("Opção inválida!");
            }

        }
    }
}
