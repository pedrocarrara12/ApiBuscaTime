import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GsonObject gsonObject = new GsonObject();

        System.out.print("Digite o nome do time: ");
        String nomeTime = scanner.nextLine();

        try {
            // Chama toda a lógica encapsulada
            Time time = gsonObject.transforma(nomeTime);

            // Imprime os dados
            System.out.println("\n=== DADOS DO TIME ===");
            System.out.println(time);

        } catch (Exception e) {
            System.out.println("Erro ao buscar o time: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    }