# 📝 Blog API (Spring Boot + JWT)

Bienvenue sur le projet **Blog API**. Il s'agit d'une API RESTful complète développée avec **Spring Boot 3**, sécurisée par **Spring Security** et des tokens **JWT** (JSON Web Tokens).

Ce projet permet la gestion complète d'un blog : utilisateurs, articles, catégories et tags.

---

## 🚀 Fonctionnalités Clés

### 🔐 Authentification & Sécurité
* **Inscription & Connexion** : Création de compte et authentification via JWT.
* **Rôles** : Gestion des permissions (`ROLE_USER`, `ROLE_ADMIN`).
* **Protection des routes** :
    * Tout le monde peut **lire** (GET) les articles.
    * Seuls les connectés peuvent **créer** (POST).
    * Seul l'auteur peut **modifier/supprimer** (PUT/DELETE) ses propres articles.

### 📝 Gestion des Articles (Posts)
* CRUD complet (Créer, Lire, Mettre à jour, Supprimer).
* Association d'une **Catégorie** unique.
* Association de multiples **Tags**.
* Attribution automatique de l'auteur (basé sur le Token connecté).

### 🏷️ Taxonomie (Catégories & Tags)
* Gestion complète des catégories et des tags.
* Vérification des doublons (impossible de créer deux fois la même catégorie).
* Sécurité sur la suppression (gestion des contraintes d'intégrité).

---

## 🛠️ Stack Technique

* **Langage** : Java 17+
* **Framework** : Spring Boot 3
    * *Spring Web* (API REST)
    * *Spring Data JPA* (ORM / Hibernate)
    * *Spring Security* (Authentification)
    * *Validation* (Vérification des entrées)
* **Base de données** : MySQL
* **Sécurité** : JJWT (Java JWT)
* **Outil de build** : Maven

---

## ⚙️ Installation et Configuration

### 1. Prérequis
* JDK 17 ou supérieur installé.
* MySQL Server en cours d'exécution.
* Maven (ou le wrapper `mvnw` inclus).

### 2. Base de données
Créez une base de données vide MySQL :

```sql
CREATE DATABASE mon_blog_db;
Configurez vos identifiants dans src/main/resources/application.properties :

Properties
spring.datasource.url=jdbc:mysql://localhost:3306/mon_blog_db
spring.datasource.username=root
spring.datasource.password=votre_mot_de_passe
3. Initialisation des Rôles (Obligatoire)

Avant de lancer l'application pour la première fois, exécutez ce script SQL pour peupler la table des rôles :

SQL
INSERT INTO roles(name) VALUES('ROLE_USER');
INSERT INTO roles(name) VALUES('ROLE_ADMIN');
4. Lancement

Dans le terminal à la racine du projet :

Bash
mvn spring-boot:run
📚 Documentation de l'API (Endpoints)
👤 Authentification (Public)

Méthode	URL	Description
POST	/api/auth/signup	Créer un nouveau compte
POST	/api/auth/signin	Se connecter (Renvoie le Token JWT)
Note : Copiez le accessToken reçu lors du login. Vous devez l'ajouter dans le Header Authorization: Bearer <votre_token> pour toutes les requêtes sécurisées ci-dessous.

📝 Articles (Posts)

Méthode	URL	Accès	Description
GET	/api/posts	🌍 Public	Voir tous les articles
GET	/api/posts/{id}	🌍 Public	Voir un article spécifique
POST	/api/posts	🔒 Connecté	Publier un nouvel article
PUT	/api/posts/{id}	👤 Auteur	Modifier son article
DELETE	/api/posts/{id}	👤 Auteur	Supprimer son article
Exemple de Body (JSON) pour créer un article :

JSON
{
  "title": "Mon super article",
  "content": "Ceci est le contenu de l'article...",
  "categoryId": 1,
  "tags": ["Java", "Tuto"]
}
📂 Catégories

Méthode	URL	Accès	Description
GET	/api/categories	🔒 Connecté	Liste des catégories
POST	/api/categories	🔒 Connecté	Créer une catégorie
PUT	/api/categories/{id}	🔒 Connecté	Renommer une catégorie
DELETE	/api/categories/{id}	🔒 Connecté	Supprimer une catégorie
🏷️ Tags

Méthode	URL	Accès	Description
GET	/api/tags	🔒 Connecté	Liste des tags
POST	/api/tags	🔒 Connecté	Créer un tag
PUT	/api/tags/{id}	🔒 Connecté	Renommer un tag
DELETE	/api/tags/{id}	🔒 Connecté	Supprimer un tag
🧪 Comment tester avec Postman ?
Inscription : Envoyez une requête POST sur /api/auth/signup avec un JSON utilisateur.

Connexion : Envoyez une requête POST sur /api/auth/signin.

Récupération du Token : Copiez la chaîne de caractères accessToken de la réponse.

Utilisation : Pour créer un article, sélectionnez l'onglet Authorization, choisissez le type Bearer Token et collez votre token.

Enjoy ! 🎉

Projet réalisé avec Spring Boot.