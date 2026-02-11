# TP SQL - JDBC
Réalisé par : Saadia El Mouden

---

# Description

Ce repository contient deux labs réalisés en Java avec JDBC :

- Lab 1 : Suivi des scripts des développeurs
- Lab 2 : Gestion des employés et machines (architecture en couches)

---

# Lab 1 : Suivi des Scripts des Développeurs

## Statistiques réalisées

1. Max scripts par jour  
2. Classement des développeurs  
3. Total scripts semaine  
4. Total pour un développeur (PreparedStatement)

---
![Chargement](/Screenshots/WhatsApp%20Image%202026-02-11%20at%2017.20.17.jpeg)


---

# Lab 2 : Gestion des Machines et Employés (Architecture DAO)

## Architecture en couches

- util : Connexion Singleton JDBC
- entities : Classes métier (Employe, Machine)
- dao : Accès aux données (CRUD)
- service : Logique métier
- app : Tests (main)

## Fonctionnalités

- CRUD Employé
- CRUD Machine
- Relation Machine ↔ Employé
- Clé étrangère avec ON DELETE CASCADE
- Mapping objet manuel

---


### Structure du projet

![Lab2 Structure](Screenshots/WhatsApp%20Image%202026-02-11%20at%2017.11.22.jpeg)

### Console d'exécution

![Lab2 Console](Screenshots/WhatsApp%20Image%202026-02-11%20at%2017.12.23.jpeg)

### Base de données (phpMyAdmin)

![Database Tables](Screenshots/WhatsApp%20Image%202026-02-11%20at%2019.48.26.jpeg)

---

# Technologies utilisées

- Java
- JDBC
- MySQL
- NetBeans
- Git & GitHub

---

