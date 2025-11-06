import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Agenda {
    private List<Contatinho> listaContatinhos;

    public Agenda() {
        listaContatinhos = new ArrayList<>();
    }

    public void addContatinho(Contatinho c) {
        listaContatinhos.add(c);
    }

    public void ordenarLista() {
        Collections.sort(listaContatinhos, Comparator.comparing(Contatinho::getNome));
    }

    public void salvarLista() {
        ordenarLista();
        try (FileWriter arquivo = new FileWriter("contatinhos.txt")) {
            for (Contatinho c : listaContatinhos) {
                arquivo.write(c.toString() + "\n");
            }
            System.out.println("Lista salva no arquivo contatinhos.txt com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo.");
        }
    }

    // 🔍 Novo método para buscar um Contatinho pelo nome
    public Contatinho buscarContatinhoPorNome(String nomeProcurado) {
        File arquivo = new File("contatinhos.txt");

        if (!arquivo.exists()) {
            System.out.println("O arquivo contatinhos.txt não existe!");
            return null;
        }

        try (Scanner leitor = new Scanner(arquivo)) {
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                // Divide a linha usando o separador #
                String[] dados = linha.split("#");

                if (dados.length == 4) {
                    String nome = dados[0];
                    String email = dados[1];
                    String telefone = dados[2];
                    String categoria = dados[3];

                    if (nome.equalsIgnoreCase(nomeProcurado)) {
                        return new Contatinho(nome, email, telefone, categoria);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Erro ao ler o arquivo.");
        }

        // Se não encontrar
        return null;
    }
}
