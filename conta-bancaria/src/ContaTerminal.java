import java.util.Scanner;
import java.util.Locale;

/** Este projeto e esta classe foram criadas para simular uma conta bancária básica. */

/* 
As regras são as seguintes:
1° Ter as variáveis Numero(int), Agencia(string),Nome CLiente(string) e saldo(decimal)
2° Permitir que os dados sejam inseridos pelo input/Scanner no terminal
3° O texto de pedido de inserção deve estar orgaizado
4° Depois de todas as informações terem sido inseridas ela deve emitir o seguinte texto: "Olá [Nome Cliente], obrigado por criar uma conta em nosso banco, sua agência é [Agencia], conta [Numero] e seu saldo [Saldo] já está disponível para saque".
*/

public class ContaTerminal
{
// Declarar as variáveis necessárias
    
    static int numero;
    static String agencia;
    static String nomeCliente;
    static double saldo;
    static Scanner input = new Scanner(System.in).useLocale(Locale.US); 
    /*  Ponto curioso, quando eu criei a variável input scanner acima eu botei no método main abaixo e estava funcionando tudo bem em todas as outras variáveis, mas quando chegou no saldo e utilizei o nextDouble deu erro. Dai eu fiquei pensativo e mudei essa variável scanner do método para a a classe e funcionou. O que poderia ser isso? */


    public static void main(String[] args) 
    {
        // Criar a 4 saidas pedindo cada variavel
        // Criar a variaveis que recebem o scanner
        
        System.out.println("----Bem vindo ao sistema bancário da DIO----");
        System.out.println("Preencha os dados abaixo para criar a sua conta.");
        System.out.println("");
        
        System.out.println("Por gentileza, insira o seu número da sua conta: ");
        numero = input.nextInt();
        System.out.println("");

        System.out.println("Por gentileza, insira o seu número da sua agência (OBS: Deve possuir o carácter especial '-'  ex: 000-0.): ");
        agencia = input.next(); // O next puro significa string
        System.out.println("");

        System.out.println("Por gentileza, insira o seu nome completo: ");
        input.nextLine(); // Limpa o enter que sobrou da leitura da agência
        nomeCliente = input.nextLine(); // O next line serve para quando é a strig é mais de uma palavra
        System.out.println("");
        
        System.out.println("Por gentileza, insira o seu saldo atual: ");
        saldo = input.nextDouble();
        System.out.println("");
        
        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numero + " e seu saldo " + saldo + " já está disponível para saque.");
        

    }
}