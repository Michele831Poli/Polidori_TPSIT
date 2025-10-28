import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        String[] nomiCavalli = {"Carmine", "Nunzio", "Renzo", "Fausto", "Ilvano"};

        System.out.print("Inserisci la lunghezza del percorso (in metri): ");
        int lunghezza = input.nextInt();

        System.out.print("Imposta la velocità dei cavalli (in m/s): ");
        double velocita = input.nextDouble();

        int indiceAzzoppato = random.nextInt(nomiCavalli.length);
        System.out.println("\n  Durante il riscaldamento, " + nomiCavalli[indiceAzzoppato] +
                " si è azzoppato e non potrà completare la gara!\n");

        System.out.println(" Inizia la gara!\n");

        CorsaCavalli[] cavalli = new CorsaCavalli[nomiCavalli.length];
        for (int i = 0; i < nomiCavalli.length; i++) {
            boolean azzoppato = (i == indiceAzzoppato);
            cavalli[i] = new CorsaCavalli(nomiCavalli[i], lunghezza, azzoppato, velocita);
        }

        CorsaCavalli.setCavalli(cavalli);

        for (CorsaCavalli c : cavalli) {
            c.start();
        }

        while (!CorsaCavalli.isGaraFinita()) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("\n La gara è finita!");
        System.out.println("Il vincitore è:  " + CorsaCavalli.getVincitore());

        input.close();
    }
}

