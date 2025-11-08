import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Por favor, digite o número da conta bancaria!");
        int numero = scanner.nextInt();

        System.out.println("Por favor, digite a agência!");
        String agencia = scanner.next();

        System.out.println("Por favor, digite seu nome!");
        String nome = scanner.next();

        System.out.println("Por favor, digite o saldo que será depositado!");
        double saldo = scanner.nextDouble();

        ContaBancaria conta_usuario = new ContaBancaria(numero, agencia, nome, saldo);

        System.out.println(conta_usuario.toString());
    }
}
class ContaBancaria{
    int numero;
    String agencia;
    String nome_cliente;
    double saldo;

    public ContaBancaria(int numero, String agencia, String nome_cliente, double saldo){
        this.numero = numero;
        this.agencia = agencia;
        this.nome_cliente = nome_cliente;
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Olá " + nome_cliente + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia
                 + ", conta " + numero + " e seu saldo de " + saldo + "R$ já está disponível para saque.";
    }
}