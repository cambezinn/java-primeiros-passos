/*
Fazer um programa para ler as medidas da largura de comprimento de um terreno retangular com casa decimal,
bem como o valor do metro quadrado do terreno com duas casas decimais. Em seguida, o programa deve mostrar o
valor da ára do terreno, bem como o valor do preço do terreno, ambos com duas casas decimais conforme o exemplo.

EXEMPLO:
Entrada:                    Saída:
10.0                        AREA = 300.00
30.0                        PRECO = 60000.00
200.00
*/

package t01_estruturasequencial;

import java.util.Scanner;
import java.util.Locale;

public class Exercicio01 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double largura = sc.nextDouble();
        double comprimento = sc.nextDouble();
        double metroQuadrado = sc.nextDouble();

        double areaTerreno = largura * comprimento;
        double precoTerreno = metroQuadrado * areaTerreno;

        System.out.printf("AREA = %.2f%n", areaTerreno);
        System.out.printf("PRECO = %.2f%n", precoTerreno);

        sc.close();
    }
}
