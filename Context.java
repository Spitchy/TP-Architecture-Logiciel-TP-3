// Contexte possède la stratégie à utiliser
public class Context {

    // Prix de la commande
    private double prixCommande;
    // Stratégie de livraison
    private LivraisonStrategy strategy;

    public Context(double prixCommande) {
        this.prixCommande = prixCommande;
    }

    public void setStrategy(LivraisonStrategy strategy) {
        this.strategy = strategy;
    }

    // Méthode pour calculer les frais de livraison en utilisant la stratégie
    // choisie
    public double calculerFraisLivraison() {
        return strategy.calculerFraisLivraison(prixCommande);
    }

    // Méthode pour exécuter la stratégie
    public double executerStrategie() {
        return strategy.calculerFraisLivraison(prixCommande);
    }
}
