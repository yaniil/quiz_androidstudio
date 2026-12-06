# GeoMaster Quiz

Application Android de quiz sur la géographie (capitales, population, superficie), développée en Kotlin à deux.

Une partie compte 10 questions de 5 types différents (QCM, valeur à estimer, insertion dans une liste triée, tri…), avec 3 vies et des scores sauvegardés sur le téléphone.

Le détail des règles et des fonctionnalités est dans [le README du module](app/src/main/java/com/example/projet_quiz/README.md).

## Technique

- Kotlin, Jetpack Compose pour l'interface
- Room pour les données des pays et l'historique des scores
- ViewModel pour l'état des écrans
- WorkManager pour les notifications de rappel

## Lancer

Ouvrir le projet dans Android Studio et lancer l'application sur un émulateur ou un téléphone (Android 7.0 minimum).
