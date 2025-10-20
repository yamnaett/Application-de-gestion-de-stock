# Application de Gestion de Stock

Application Java pour gérer le stock d'un magasin de produits informatiques utilisant Hibernate et MySQL.

## Technologies utilisées
- Java 17
- Hibernate 5.6.15
- MySQL 8.0
- Maven

## Structure du projet
- **ma.projet.classes**: Entités JPA
- **ma.projet.dao**: Interface DAO générique
- **ma.projet.service**: Services métier
- **ma.projet.util**: Classes utilitaires (HibernateUtil)
- **ma.projet.test**: Classes de test

## Fonctionnalités
- Gestion des catégories de produits
- Gestion des produits
- Gestion des commandes
- Requêtes personnalisées (produits par catégorie, par date, par prix)

## Configuration
Modifier le fichier `hibernate.cfg.xml` avec vos identifiants MySQL:
```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">VOTRE_MOT_DE_PASSE</property>
```

## Exécution
Exécuter la classe `TestGestionStock.java` pour tester toutes les fonctionnalités.
