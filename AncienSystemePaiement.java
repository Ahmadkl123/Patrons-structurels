public class AncienSystemePaiement {
    private double solde;

    public AncienSystemePaiement(double soldeInitial) {
        this.solde = soldeInitial;
    }

    public boolean effectuerPaiement(double somme) {
        if (somme <= 0) {
            System.out.println("[AncienSysteme] Montant invalide : " + somme + " DH.");
            return false;
        }
        if (solde >= somme) {
            solde -= somme;
            System.out.println("[AncienSysteme] Paiement de " + somme + " DH accepté. Nouveau solde : " + solde + " DH.");
            return true;
        } else {
            System.out.println("[AncienSysteme] Échec : solde insuffisant (" + solde + " DH disponible pour " + somme + " DH).");
            return false;
        }
    }

    public double verifierSolde() {
        return solde;
    }
}
