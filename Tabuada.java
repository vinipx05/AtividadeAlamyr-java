import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        sc.close();

        String nomeArquivo = "tabuada_" + num + ".txt";

        try {
            FileWriter arquivo = new FileWriter(nomeArquivo);
            for (int i = 1; i <= 10; i++) {
                arquivo.write(num + " x " + i + " = " + (num * i) + "\n");
            }
            arquivo.close();
            System.out.println("Tabuada salva no arquivo: " + nomeArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao criar o arquivo.");
        }
    }
}
