import br.com.calculadora.bean.Calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Calculadora calculadora = new Calculadora();

            boolean continuar = true;

            while (continuar) {
                try {
                    System.out.print("Digite o primeiro número: ");
                    double num01 = scanner.nextDouble();


                    System.out.print("Digite o segundo número: ");
                    double num02 = scanner.nextDouble();


                    System.out.print("Escolha a operação: \n 1-(+) \n 2-(-) \n 3-(*) \n 4-(/) \n > ");
                    int operacao = scanner.nextInt();


                    double resultado;

                    switch (operacao) {
                        case 1:
                            resultado = calculadora.somar(num01, num02);
                            break;

                        case 2:
                            resultado = calculadora.subtrair(num01, num02);
                            break;

                        case 3:
                            resultado = calculadora.multiplicar(num01, num02);
                            break;

                        case 4:
                            resultado = calculadora.dividir(num01, num02);
                            break;
                        default:
                            System.out.print("Operação inválida");
                            continue;
                    }

                    System.out.println("O seu resultado é:" + resultado);

                    System.out.println("Deseja fazer outra operação? (s/n): ");
                    String resposta = scanner.next();

                    if (resposta.equalsIgnoreCase("n")) {
                        continuar = false;
                        System.out.println("Encerrando a calculadora...");
                    }
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                    scanner.nextLine();
                }
            }

            scanner.close();
        }
    }
