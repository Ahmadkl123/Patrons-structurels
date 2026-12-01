public class AdaptateurPaiement implements Paiement {
    private final AncienSystemePaiement ancienSysteme;

    public AdaptateurPaiement(AncienSystemePaiement ancienSysteme) {
        this.ancienSysteme = ancienSysteme;
    }

    @Override
    public boolean payer(double montant) {
        return ancienSysteme.effectuerPaiement(montant);
    }
}