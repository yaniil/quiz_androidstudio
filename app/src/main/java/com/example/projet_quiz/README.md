# GeoMaster Quiz

## 👥 Équipe de projet
- Identifiant Moodle : ZY 
- Membres de l’équipe :
    - Zekhnine Yani
    - Ouljihate Ayoub


## Description du jeu

**GeoMaster Quiz** est un jeu de quiz éducatif sur la géographie mondiale.  
Le joueur répond à une série de questions portant sur différents thèmes liés aux pays du monde.

### Thèmes disponibles
- Capitales
- Population
- Superficie

## Types de questions
Le jeu propose 5 types de questions, choisis aléatoirement :
1. **Précision** (valeur numérique avec tolérance)
2. **QCM**
3. **Insertion** (placer un élément à la bonne position dans une liste triée)
4. **Tri** (ordonner plusieurs éléments)
5. **Tri dynamique** (construction progressive d’un ordre)

Deux questions consécutives ne peuvent pas être du même type.

##  Règles du jeu
- Une partie contient **10 questions**.
- Chaque question rapporte **0 à 3 points**.
- Le joueur commence avec **3 vie** 
- Une mauvaise réponse fait perdre **1 vie**.
- La partie se termine lorsque :
    - les 10 questions sont jouées, ou
    - le joueur n’a plus de vies.

## Mode Gratuit / Premium
- **Mode gratuit** :
    - Une partie jouable toutes les X minutes (cooldown).
    - Une notification est envoyée lorsque le joueur peut rejouer.
- **Mode premium** :
    - Parties illimitées.
    - Pas de cooldown ni de notification.

##  Données utilisées
- **Type de données** : informations sur les pays du monde
- **Contenu** :
    - Nom du pays
    - Capitale
    - Population du pays
    - Superficie du pays
    - Population de la capitale 
    - Superficie de la capitale 

## Source des données
- Données issues de sources ouvertes 

### Taille du jeu de données
- 90 pays 

### Technique d’acquisition
- Recherche de jeu de données sur Internet
### Mise en base de données
- Base de données locale **SQLite** via **Room (Android)**.
- Entités persistées dans une base embarquée sur l’appareil.

##  Aspects techniques notables
- Application Android développée en **Kotlin**
- Interface réalisée avec **Jetpack Compose**
- Architecture **MVVM**
- Gestion des tâches différées avec **WorkManager**
- Notifications Android

