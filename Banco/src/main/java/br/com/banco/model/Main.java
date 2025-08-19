package br.com.banco.model;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco();
        boolean rodando = true;

        while (rodando) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Criar conta corrente");
            System.out.println("2 - Criar conta poupança");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Listar contas");
            System.out.println("6 - Consultar saldo");
            System.out.println("7 - Sair");
            System.out.print("Escolha: ");

            int op;
            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite um número.");
                continue;
            }

            switch (op) {
                case 1 -> { 
                    System.out.print("Número da conta: ");
                    String numero = sc.nextLine();

                    if (banco.buscarConta(numero) != null) {
                        System.out.println("Já existe uma conta com esse número.");
                        break;
                    }

                    System.out.print("Titular: ");
                    String titular = sc.nextLine();
                    System.out.print("Limite da conta corrente: ");
                    double limite = Double.parseDouble(sc.nextLine());

                    banco.adicionarConta(new ContaCorrente(numero, titular, limite));
                    System.out.println("Conta corrente criada com sucesso!");
                }
                case 2 -> { 
                    System.out.print("Número da conta: ");
                    String numero = sc.nextLine();

                    if (banco.buscarConta(numero) != null) {
                        System.out.println("Já existe uma conta com esse número.");
                        break;
                    }

                    System.out.print("Titular: ");
                    String titular = sc.nextLine();

                    banco.adicionarConta(new ContaPoupanca(numero, titular));
                    System.out.println("Conta poupança criada com sucesso!");
                }
                case 3 -> { 
                    System.out.print("Número da conta: ");
                    String numero = sc.nextLine();
                    ContaBancaria conta = banco.buscarConta(numero);

                    if (conta == null) {
                        System.out.println("Conta não encontrada.");
                        break;
                    }

                    System.out.print("Valor a depositar: ");
                    double valor = Double.parseDouble(sc.nextLine());

                    if (valor <= 0) {
                        System.out.println("O valor do depósito deve ser positivo.");
                        break;
                    }

                    conta.depositar(valor);
                    System.out.println("Depósito realizado! Saldo atual: " + conta.consultarSaldo());
                }
                case 4 -> { 
                    System.out.print("Número da conta: ");
                    String numero = sc.nextLine();
                    ContaBancaria conta = banco.buscarConta(numero);

                    if (conta == null) {
                        System.out.println("Conta não encontrada.");
                        break;
                    }

                    System.out.print("Valor a sacar: ");
                    double valor = Double.parseDouble(sc.nextLine());

                    if (valor <= 0) {
                        System.out.println("O valor do saque deve ser positivo.");
                        break;
                    }

                    if (conta.sacar(valor)) {
                        System.out.println("Saque realizado! Saldo atual: " + conta.consultarSaldo());
                    } else {
                        System.out.println("Saldo insuficiente ou limite excedido.");
                    }
                }
                case 5 -> { 
                    if (banco.listarContas().isEmpty()) {
                        System.out.println("Não há contas cadastradas.");
                    } else {
                        banco.listarContas().forEach(System.out::println);
                    }
                }
                case 6 -> { 
                    System.out.print("Número da conta: ");
                    String numero = sc.nextLine();
                    ContaBancaria conta = banco.buscarConta(numero);

                    if (conta != null) {
                        System.out.println("Saldo da conta " + conta.getNumero() + ": " + conta.consultarSaldo());
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                }
        

        case 7 -> { 
                    rodando = false;
                    System.out.println("Encerrando sistema...");
                }
                default -> System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}



