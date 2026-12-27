# Exercices de threads en Java

| Dossier | Contenu | Classe à lancer |
|---|---|---|
| Exercice1_CompletableFuture | Traitement d'une commande avec 3 tâches en parallèle | test1 |
| Exercice2_Student_Dashboard | Interface Swing qui charge profil, notes et emploi du temps avec ExecutorService | Main |

Chaque exercice contient `src/` (code source) et `out/` (classes compilées, Java 25).

## Exécution

Depuis le dossier d'un exercice :

    javac -encoding UTF-8 -d out src/*.java
    java -cp out test1     (exercice 1)
    java -cp out Main      (exercice 2)
