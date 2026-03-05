package exercicio03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String usuario, tipoTarifa;

        System.out.print("Informe o nome do Usuário: ");
        usuario = sc.next();
        sc.nextLine();
        System.out.print("Tipo de Tarifa: Professor ou Estudante ou Comum: ");
        tipoTarifa = sc.next();

        BilheteUnico bilhete = new BilheteUnico(usuario, tipoTarifa);

        bilhete.passarNaCatraca();
        System.out.println("Saldo atual R$ " + bilhete.saldo);
        bilhete.carregar(10);
        bilhete.passarNaCatraca();
        System.out.println("Saldo atual R$ " + bilhete.saldo);
    }
}
