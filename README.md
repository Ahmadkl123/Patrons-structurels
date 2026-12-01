# TP6 - Adaptateur de paiement

Ce projet Java illustre le **pattern Adapter**. Il permet d'utiliser l'ancien
systeme de paiement (`AncienSystemePaiement`) a travers une interface moderne
et standardisee (`Paiement`).

## Structure

- `Paiement.java` : interface commune exposant la methode `payer(double)`.
- `AncienSystemePaiement.java` : ancienne implementation qui gere le solde.
- `AdaptateurPaiement.java` : adapte l'ancien systeme a l'interface `Paiement`.
- `Main.java` : classe principale contenant les cas de test.

## Fonctionnement

Le programme demarre avec un solde de 800 DH et teste trois paiements :

1. Paiement de 200 DH : accepte.
2. Paiement de 500 DH : accepte.
3. Paiement de 300 DH : refuse, car le solde restant est insuffisant.

## Compilation

Depuis le dossier du projet :

```bash
javac *.java
```

## Execution

```bash
java Main
```
