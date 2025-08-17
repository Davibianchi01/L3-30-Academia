import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int codigo, codigoMaisAlto = 0, codigoMaisBaixo = 0, codigoMaisGordo = 0, codigoMaisMagro = 0;
        double altura, peso;
        double maisAlto = Double.MIN_VALUE, maisBaixo = Double.MAX_VALUE;
        double maisGordo = Double.MIN_VALUE, maisMagro = Double.MAX_VALUE;
        double somaAltura = 0, somaPeso = 0;
        int contador = 0;

        while (true) {
            System.out.print("Código do cliente (0 para encerrar): ");
            codigo = scanner.nextInt();
            if (codigo == 0) {
                break;
            }

            System.out.print("Altura (m): ");
            altura = scanner.nextDouble();

            System.out.print("Peso (kg): ");
            peso = scanner.nextDouble();

            if (altura > maisAlto) {
                maisAlto = altura;
                codigoMaisAlto = codigo;
            }
            if (altura < maisBaixo) {
                maisBaixo = altura;
                codigoMaisBaixo = codigo;
            }
            if (peso > maisGordo) {
                maisGordo = peso;
                codigoMaisGordo = codigo;
            }
            if (peso < maisMagro) {
                maisMagro = peso;
                codigoMaisMagro = codigo;
            }

            somaAltura += altura;
            somaPeso += peso;
            contador++;
        }

        if (contador > 0) {
            double mediaAltura = somaAltura / contador;
            double mediaPeso = somaPeso / contador;

            System.out.println("Cliente mais alto: Código " + codigoMaisAlto + ", Altura " + maisAlto);
            System.out.println("Cliente mais baixo: Código " + codigoMaisBaixo + ", Altura " + maisBaixo);
            System.out.println("Cliente mais gordo: Código " + codigoMaisGordo + ", Peso " + maisGordo);
            System.out.println("Cliente mais magro: Código " + codigoMaisMagro + ", Peso " + maisMagro);
            System.out.println("Média das alturas: " + mediaAltura);
            System.out.println("Média dos pesos: " + mediaPeso);
        } else {
            System.out.println("Nenhum dado foi informado.");
        }
    }
}
