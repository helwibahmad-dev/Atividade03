package exercicio01;

import java.util.Scanner;

public class Teste {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Funcionario gerente = new Gerente("Paulo", 1200.0);
        Funcionario programador = new Programador("Bruna", 2100.0);

        int opcao;
        do{
            System.out.println("\n--------MENU-PARA-USUARIOS--------");
            System.out.println("|1- Imprimir dados do Gerente      |");
            System.out.println("|2- Imprimir dados do Programador  |");
            System.out.println("|3- Aumentar salário do Gerente    |");
            System.out.println("|4- Aumentar salário do Programador|");
            System.out.println("|0- Sair                           |");
            System.out.println("|----------------------------------|");
            System.out.println("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao){
                case 1:
                    System.out.println("Gerente: " + gerente.getNome() + "| Salário: " + gerente.getSalario());
                    break;
                case 2:
                    System.out.println("Programador: " + programador.getNome() + "|Salário: " + programador.getSalario());
                    break;
                case 3:
                    gerente.aumentaSalario();
                    System.out.println("Salário do gerente atualizado!");
                    break;
                case 4:
                    programador.aumentaSalario();
                    System.out.println("Salário de programador atualizado!");
                    break;
                case 0:
                    System.out.println("Finalizando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        sc.close();
    }
}
