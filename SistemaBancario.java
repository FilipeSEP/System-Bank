import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double saldo = 1000.00;
        int opcao;
        
        do {
            System.out.println("\n🏦 BANCO JAVA 🏦");
            System.out.println("=================");
            System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
            System.out.println("\n1. Depositar");
            System.out.println("2. Sacar");
            System.out.println("3. Consultar Saldo");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            
            switch (opcao) {
                case 1:
                    System.out.print("Valor para depósito: R$ ");
                    double deposito = scanner.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("✅ Depósito realizado!");
                    } else {
                        System.out.println("❌ Valor inválido!");
                    }
                    break;
                    
                case 2:
                    System.out.print("Valor para saque: R$ ");
                    double saque = scanner.nextDouble();
                    if (saque > 0 && saque <= saldo) {
                        saldo -= saque;
                        System.out.println("✅ Saque realizado!");
                    } else {
                        System.out.println("❌ Saldo insuficiente ou valor inválido!");
                    }
                    break;
                    
                case 3:
                    System.out.println("💰 Saldo atual: R$ " + String.format("%.2f", saldo));
                    break;
                    
                case 4:
                    System.out.println("👋 Obrigado por usar nosso banco!");
                    break;
                    
                default:
                    System.out.println("❌ Opção inválida!");
            }
            
        } while (opcao != 4);
        
        scanner.close();
    }
}