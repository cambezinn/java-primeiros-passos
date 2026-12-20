/*
Faça um programa para ler um número indeterminado de dados, contendo cada um, a
idade de um indivíduo. O último dado, que não entrará nos cálculos, contem um valor
de idade negativa. Calcular e imprimir a idade média desde grupo de indivíduos. Se for
entrado um valor negativo na primeira vez, mostrar a mensagem "impossível calcular".

EXEMPLO:
Entrada:                    Saída:
31                          34.67
27
46
-5

Entrada:                    Saída:
-10                         impossivel calcular
 */

package t03_estruturarepetitiva;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int idade = sc.nextInt();

        int somaIdade = 0;
        int totalIndividuos = 0;

        if (idade < 0) {
            System.out.println("impossivel calcular");
        }else{
            while(idade >= 0){
                somaIdade += idade;
                totalIndividuos++;

                idade = sc.nextInt();
            }

            double media = (double) somaIdade / totalIndividuos;
            System.out.printf("%.2f%n", media);
        }

        sc.close();
    }
}