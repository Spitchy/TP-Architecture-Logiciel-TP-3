public class ExpressStrategy implements LivraisonStrategy {

    // Méthode pour calculer les frais de livraison en fonction du prix de la
    // commande
    @Override
    public double calculerFraisLivraison(double prixCommande) {
        if (prixCommande >= 100) {
            return 0;
        } else {
            return 10;
        }
    }

}
