package ma.projet.service;

import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class CommandeService implements IDao<Commande> {

    @Override
    public boolean create(Commande o) {
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            session.save(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public boolean update(Commande o) {
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            session.update(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public boolean delete(Commande o) {
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            session.delete(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public Commande findById(int id) {
        Session session = null;
        Commande commande = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            commande = session.get(Commande.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return commande;
    }

    @Override
    public List<Commande> findAll() {
        Session session = null;
        List<Commande> commandes = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            commandes = session.createQuery("from Commande").list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return commandes;
    }

    // Méthode pour afficher les produits commandés entre deux dates
    public List<Produit> findProduitsEntreDeuxDates(Date dateDebut, Date dateFin) {
        Session session = null;
        List<Produit> produits = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            produits = session.createQuery(
                            "SELECT DISTINCT lcp.produit FROM LigneCommandeProduit lcp " +
                                    "WHERE lcp.commande.date BETWEEN :debut AND :fin")
                    .setParameter("debut", dateDebut)
                    .setParameter("fin", dateFin)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return produits;
    }

    // Méthode pour afficher les produits d'une commande avec leurs quantités
    public void afficherProduitsCommande(int commandeId) {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            Commande commande = session.get(Commande.class, commandeId);

            if (commande != null) {
                System.out.println("Commande : " + commande.getId() +
                        "     Date : " + commande.getDate());
                System.out.println("Liste des produits :");
                System.out.println("Référence\tPrix\tQuantité");

                List<LigneCommandeProduit> lignes = session.createQuery(
                                "FROM LigneCommandeProduit lcp WHERE lcp.commande.id = :cmdId")
                        .setParameter("cmdId", commandeId)
                        .list();

                for (LigneCommandeProduit ligne : lignes) {
                    System.out.println(ligne.getProduit().getReference() + "\t\t" +
                            ligne.getProduit().getPrix() + " DH\t" +
                            ligne.getQuantite());
                }
            } else {
                System.out.println("Commande introuvable.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}