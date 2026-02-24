Parfait Marwa 👩‍💻✨
Voici un **README simple, clair et bien organisé en français**, prêt à copier-coller dans ton `README.md` sur GitHub 👇

---

````markdown
# 💳 Système de Gestion Bancaire (Java + PostgreSQL)

## 📌 Description

Ce projet est une application simple de gestion bancaire développée en Java.

Elle permet :

- La création de comptes bancaires
- Le dépôt et le retrait d’argent
- La gestion des comptes épargne avec calcul des intérêts
- La gestion d’exception personnalisée
- La connexion à une base de données PostgreSQL via JDBC
- La gestion d’une relation One-To-Many (Banque → Plusieurs Comptes)

---

## 🏗️ Structure du Projet

JEE/
- Banque.java
- Compte.java
- CompteEpargne.java
- MontantNonValideException.java
- ConnexionDb.java
- TestCompte.java
- banque.sql
- compte.sql
- postgresql-42.7.10.jar
- README.md

---

## 🗄️ Configuration de la Base de Données

### 1️⃣ Création de la base

```sql
CREATE DATABASE banque;
````

### 2️⃣ Création de la table banque

```sql
CREATE TABLE banque (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    adresse VARCHAR(150)
);
```

### 3️⃣ Création de la table compte

```sql
CREATE TABLE compte (
    id SERIAL PRIMARY KEY,
    proprietaire VARCHAR(100) NOT NULL,
    solde DOUBLE PRECISION NOT NULL CHECK (solde >= 0),
    banque_id INT,
    FOREIGN KEY (banque_id) REFERENCES banque(id) ON DELETE CASCADE
);
```

---

## ⚙️ Configuration JDBC

Dans le fichier `ConnexionDb.java` :

```java
String url = "jdbc:postgresql://localhost:5432/banque";
String user = "postgres";
String password = "1234";
```

⚠️ Modifier le mot de passe selon votre configuration PostgreSQL.

---

## ▶️ Compilation du Projet

```bash
javac -cp postgresql-42.7.10.jar *.java
```

---

## ▶️ Exécution (Windows)

```bash
java -cp .;postgresql-42.7.10.jar TestCompte
```

---


