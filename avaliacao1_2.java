import java.util.Scanner;

public class avaliacao1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];

        // Receber as 8 notas anuais
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i+1) + "º bimestre: ");
            notas[i] = sc.nextDouble();
        }

        // Calcular médias bimestrais (já são as notas digitadas, mas mantendo variável para clareza)
        double n1 = notas[0];
        double n2 = notas[1];
        double n3 = notas[2];
        double n4 = notas[3];
        double n5 = notas[4];
        double n6 = notas[5];
        double n7 = notas[6];
        double n8 = notas[7];

        // Calcular médias semestrais
        double media1Semestre = (n1 + n2 + n3 + n4) / 4.0;
        double media2Semestre = (n5 + n6 + n7 + n8) / 4.0;

        // Calcular média final
        double mediaFinal = (media1Semestre + media2Semestre) / 2.0;

        // Exibir resultados formatados
        System.out.println("\nPráticas\n");
        System.out.println("1o Bimestre: " + n1);
        System.out.println("2o Bimestre: " + n2);
        System.out.println("3o Bimestre: " + n3);
        System.out.println("4o Bimestre: " + n4);
        System.out.println("1o Semestre: " + String.format("%.2f", media1Semestre));
        System.out.println("----------------------");
        System.out.println("5o Bimestre: " + n5);
        System.out.println("6o Bimestre: " + n6);
        System.out.println("7o Bimestre: " + n7);
        System.out.println("8o Bimestre: " + n8);
        System.out.println("2o Semestre: " + String.format("%.2f", media2Semestre));
        System.out.println("-----------------------");
        System.out.println("Média Final: " + String.format("%.2f", mediaFinal));

        sc.close();
    }
}
