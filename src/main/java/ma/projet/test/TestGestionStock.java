package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeProduitService;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestGestionStock {

    public static void main(String[] args) {
        // Initialiser les services
        CategorieService categorieService = new CategorieService();
        ProduitService produitService = new ProduitService();
        CommandeService commandeService = new CommandeService();
        LigneCommandeProduitService ligneService = new LigneCommandeProduitService();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        try {
            // 1. Créer des catégories
            System.out.println("=== Test 1: Création des catégories ===");
            Categorie cat1 = new Categorie("CAT01", "Ordinateurs");
            Categorie cat2 = new Categorie("CAT02", "Imprimantes");
            Categorie cat3 = new Categorie("CAT03", "Accessoires");

            categorieService.create(cat1);
            categorieService.create(cat2);
            categorieService.create(cat3);
            System.out.println("Catégories créées avec succès!\n");

            // 2. Créer des produits
            System.out.println("=== Test 2: Création des produits ===");
            Produit p1 = new Produit("ES12", 120, cat1);
            Produit p2 = new Produit("ZR85", 100, cat2);
            Produit p3 = new Produit("EE85", 200, cat1);
            Produit p4 = new Produit("PP01", 50, cat3);
            Produit p5 = new Produit("XX45", 150, cat2);

            produitService.create(p1);
            produitService.create(p2);
            produitService.create(p3);
            produitService.create(p4);
            produitService.create(p5);
            System.out.println("Produits créés avec succès!\n");

            // 3. Créer des commandes
            System.out.println("=== Test 3: Création des commandes ===");
            Date date1 = sdf.parse("14/03/2013");
            Date date2 = sdf.parse("20/05/2013");

            Commande cmd1 = new Commande(date1);
            Commande cmd2 = new Commande(date2);

            commandeService.create(cmd1);
            commandeService.create(cmd2);
            System.out.println("Commandes créées avec succès!\n");

            // 4. Créer des lignes de commande
            System.out.println("=== Test 4: Ajout de produits aux commandes ===");
            LigneCommandeProduit lcp1 = new LigneCommandeProduit(7, p1, cmd1);
            LigneCommandeProduit lcp2 = new LigneCommandeProduit(14, p2, cmd1);
            LigneCommandeProduit lcp3 = new LigneCommandeProduit(5, p3, cmd1);
            LigneCommandeProduit lcp4 = new LigneCommandeProduit(10, p5, cmd2);

            ligneService.create(lcp1);
            ligneService.create(lcp2);
            ligneService.create(lcp3);
            ligneService.create(lcp4);
            System.out.println("Lignes de commande créées avec succès!\n");

            // 5. Test: Afficher les produits par catégorie
            System.out.println("=== Test 5: Produits par catégorie ===");
            List<Produit> produitsOrdinateurs = produitService.findByCategorie(cat1);
            System.out.println("Produits de la catégorie 'Ordinateurs':");
            for (Produit p : produitsOrdinateurs) {
                System.out.println("- " + p.getReference() + " : " + p.getPrix() + " DH");
            }
            System.out.println();

            // 6. Test: Afficher les produits commandés entre deux dates
            System.out.println("=== Test 6: Produits commandés entre deux dates ===");
            Date debut = sdf.parse("01/03/2013");
            Date fin = sdf.parse("31/05/2013");
            List<Produit> produitsEntreDeuxDates =
                    commandeService.findProduitsEntreDeuxDates(debut, fin);
            System.out.println("Produits commandés entre le 01/03/2013 et le 31/05/2013:");
            for (Produit p : produitsEntreDeuxDates) {
                System.out.println("- " + p.getReference() + " : " + p.getPrix() + " DH");
            }
            System.out.println();

            // 7. Test: Afficher les produits d'une commande
            System.out.println("=== Test 7: Détail d'une commande ===");
            commandeService.afficherProduitsCommande(cmd1.getId());
            System.out.println();

            // 8. Test: Produits avec prix > 100 DH (requête nommée)
            System.out.println("=== Test 8: Produits avec prix > 100 DH ===");
            List<Produit> produitsPrixSup100 = produitService.findProduitsPrixSuperieurs100();
            System.out.println("Produits dont le prix est supérieur à 100 DH:");
            for (Produit p : produitsPrixSup100) {
                System.out.println("- " + p.getReference() + " : " + p.getPrix() + " DH");
            }

        } catch (ParseException e) {
            e.printStackTrace();
        } finally {
            // Fermer la SessionFactory
            HibernateUtil.shutdown();
        }
    }
}
