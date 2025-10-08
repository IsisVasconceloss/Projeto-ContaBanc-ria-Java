

import treinopoo.Conta;

import java.util.Scanner;

public class ContaBancaria {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int opcao;

            Conta conta = new Conta(00020, "Isis", 1000);

              do {

                  System.out.println("====MENU CONTA BANCÁRIA====");
                  System.out.println("1- Saque");
                  System.out.println("2- Depósito");
                  System.out.println("3- Consultar Saldo");
                  System.out.println("4- Sair");
                  System.out.println("Escolha uma opção");

                  opcao = scan.nextInt();

                      switch (opcao) {
                          case 1:
                              System.out.println("Você escolheu: Saque ");
                              System.out.println("Digite o valor que deseja sacar: ");
                              double sacar = scan.nextDouble();
                              conta.sacar(sacar);
                              break;

                          case 2:
                                System.out.println("Você escolheu: Depósito");
                                System.out.println("Digite o valor que deseja depositar: ");
                                double depositar = scan.nextDouble();
                                conta.depositar(depositar);
                                break;

                          case 3:
                              System.out.println("Você escolheu: Consultar Saldo");
                              conta.consultarSaldo();
                              break;

                          case 4:
                                System.out.println("Saindo do programa...");
                                break;

                                default:
                                    System.out.println("Opção inválida. Tente novamente.");

                  }
              } while (opcao != 4);

              scan.close();
    }
}


