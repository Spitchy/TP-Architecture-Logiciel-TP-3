
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Création d'un scanner pour lire les entrées utilisateur
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le prix de la commande: ");
        double prixCommande = scanner.nextDouble();

        // Création du contexte avec le prix de la commande
        Context context = new Context(prixCommande);

        // Choix de la stratégie de livraison
        System.out.println("Choisissez une stratégie de livraison:");
        System.out.println("1. Standard");
        System.out.println("2. Express");
        System.out.println("3. International");
        System.out.print("Votre choix (1-3): ");
        int choix = scanner.nextInt();

        // Définition de la stratégie en fonction du choix de l'utilisateur
        switch (choix) {
            case 1:
                context.setStrategy(new StandardStrategy());
                break;
            case 2:
                context.setStrategy(new ExpressStrategy());
                break;
            case 3:
                context.setStrategy(new InternationalStrategy());
                break;
            default:
                System.out.println("Choix invalide. Utilisation de la stratégie Standard par défaut.");
                context.setStrategy(new StandardStrategy());
                break;
        }

        // Calcul et affichage des frais de livraison
        double fraisLivraison = context.calculerFraisLivraison();
        System.out.println("Frais de livraison: " + fraisLivraison + " euros");

        scanner.close();
    }

}
