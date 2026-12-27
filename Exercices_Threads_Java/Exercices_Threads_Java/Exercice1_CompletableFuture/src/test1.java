
import java.util.concurrent.*;

public class test1 {

        public static void main(String[] args) {

            ExecutorService executor =
                    Executors.newFixedThreadPool(3);

            System.out.println("Debut du traitement...");

            // Tache 1 : Verification du stock
            CompletableFuture<String> stock =
                    CompletableFuture.supplyAsync(() -> {
                        pause(2000);
                        return "Stock disponible";
                    }, executor);

            // Tache 2 : Calcul du prix
            CompletableFuture<Double> prix =
                    CompletableFuture.supplyAsync(() -> {
                        pause(3000);
                        return 250.0;
                    }, executor);

            // Tache 3 : Verification du client
            CompletableFuture<String> client =
                    CompletableFuture.supplyAsync(() -> {
                        pause(1500);
                        return "Client valide";
                    }, executor);

            // Afficher les resultats
            stock.thenAccept(System.out::println);
            prix.thenAccept(p ->
                    System.out.println("Prix : " + p + " DH")
            );
            client.thenAccept(System.out::println);

            // Attendre la fin de toutes les taches
            CompletableFuture.allOf(stock, prix, client)
                    .thenRun(() ->
                            System.out.println("Commande traitee !")
                    )
                    .join();

            executor.shutdown();
        }

        public static void pause(int temps) {
            try {
                Thread.sleep(temps);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }
    }


