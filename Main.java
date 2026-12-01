public class Main {
    public static void main(String[] args) {
        // Solde initial choisi par exemple à 800 DH pour tester 200 DH, 500 DH puis un dépassement
        AncienSystemePaiement ancienSysteme = new AncienSystemePaiement(800.0);
        Paiement paiement = new AdaptateurPaiement(ancienSysteme);

        System.out.println("Solde initial : " + ancienSysteme.verifierSolde() + " DH\n");

        // Test 1 : paiement de 200 DH
        System.out.println("--- Test 1 : Paiement de 200 DH ---");
        paiement.payer(200.0);

        // Test 2 : paiement de 500 DH
        System.out.println("\n--- Test 2 : Paiement de 500 DH ---");
        paiement.payer(500.0);

        // Test 3 : paiement supérieur au solde disponible (reste 100 DH, on tente 300 DH)
        System.out.println("\n--- Test 3 : Paiement supérieur au solde disponible (300 DH) ---");
        paiement.payer(300.0);

        System.out.println("\nSolde final vérifié via l'ancien système : " + ancienSysteme.verifierSolde() + " DH");
    }
}