import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();

        System.out.print("Quantos contatinhos deseja adicionar? ");
        int qtd = sc.nextInt();
        sc.nextLine(); // limpar o buffer

        for (int i = 0; i < qtd; i++) {
            System.out.println("\nContatinho " + (i + 1) + ":");
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Telefone: ");
            String telefone = sc.nextLine();
            System.out.print("Categoria: ");
            String categoria = sc.nextLine();

            agenda.addContatinho(new Contatinho(nome, email, telefone, categoria));
        }

        agenda.salvarLista();

        System.out.print("\nDigite o nome do contatinho que deseja buscar: ");
        String nomeBusca = sc.nextLine();

        Contatinho encontrado = agenda.buscarContatinhoPorNome(nomeBusca);

        if (encontrado != null) {
            System.out.println("\nContatinho encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("\nContatinho não encontrado!");
        }

        sc.close();
    }
}
