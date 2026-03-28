# Epitale

Jeu d'aventure RPG 2D inspiré d'Undertale. Tu incarnes un héros qui doit sauver Valentine, une étudiante d'Epitech kidnappée et transformée en monstre par le mystérieux Ludovick.

---

## Prérequis

Avant de commencer, assure-toi d'avoir installé :

- **Java 17 ou supérieur** — [Télécharger ici](https://adoptium.net/)
- **Git** — pour cloner le projet

Tu peux vérifier ta version de Java avec :
```bash
java -version
```

---

## Installation

### 1. Cloner le projet
```bash
git clone https://github.com/EpitechMscProPromo2028/T-JAV-501-PAR_26.git
cd T-JAV-501-PAR_26
```

### 2. Lancer le jeu
```bash
./gradlew run
```

> **Windows** : utilise `gradlew.bat run` à la place de `./gradlew run`

C'est tout. Gradle télécharge automatiquement toutes les dépendances au premier lancement.

---

## Commandes du jeu

| Action | Touche par défaut |
|--------|------------------|
| Se déplacer | Z / Q / S / D |
| Interagir / Parler | E |
| Pause | Echap |

Les touches sont reconfigurables dans le menu **Options**.

---

## Structure du projet

```
T-JAV-501-PAR_26/
├── core/               # Code source principal du jeu
│   └── src/
│       ├── main/java/  # Code de production
│       └── test/java/  # Tests unitaires
├── lwjgl3/             # Point d'entrée desktop (lance la fenêtre)
├── assets/             # Images, sons, maps et dialogues
│   ├── maps/           # Cartes .tmx (éditées avec Tiled)
│   ├── images/         # Sprites des personnages
│   ├── sounds/         # Musiques et effets sonores
│   └── dialogues.json  # Tous les textes et dialogues du jeu
└── build.gradle        # Configuration du build
```

---

## Ouvrir dans un IDE

### IntelliJ IDEA (recommandé)
1. Ouvre IntelliJ IDEA
2. `File > Open` → sélectionne le dossier du projet
3. Attends que Gradle indexe le projet (barre de progression en bas)
4. Lance le jeu via `lwjgl3/src/main/java/io/github/epitale/lwjgl3/Lwjgl3Launcher.java` (clic droit → `Run`)

### Eclipse
1. `File > Import > Gradle > Existing Gradle Project`
2. Sélectionne le dossier du projet
3. Lance `Lwjgl3Launcher.java`

---

## Commandes utiles

```bash
# Lancer le jeu
./gradlew run

# Compiler sans lancer
./gradlew build

# Lancer les tests unitaires
./gradlew test

# Générer le rapport de couverture des tests
./gradlew jacocoTestReport
# Rapport disponible dans : build/reports/jacoco/test/html/index.html

# Générer la Javadoc
./gradlew javadoc
# Documentation disponible dans : build/docs/javadoc/
```

---

## Technologies utilisées

| Technologie | Rôle |
|-------------|------|
| Java 17 | Langage principal |
| LibGDX 1.12 | Framework de jeu (rendu, input, audio) |
| Tiled Map Editor | Création des cartes |
| Gradle | Gestion des dépendances et build |
| JUnit 5 + Mockito | Tests unitaires |

---

## Problèmes fréquents

**Le jeu ne démarre pas**
- Vérifie que tu as Java 17+ avec `java -version`
- Sur Linux/Mac, assure-toi que `gradlew` est exécutable : `chmod +x gradlew`

**Erreur Gradle au premier lancement**
- Vérifie ta connexion internet (Gradle télécharge les dépendances)
- Supprime le dossier `.gradle` et relance

**Écran noir au démarrage**
- Attends quelques secondes, le chargement peut prendre du temps au premier lancement

---

## Équipe

Projet réalisé dans le cadre du module **T-JAV-501** à Epitech Paris (promotion 2028).

| Rôle | Responsabilités |
|------|----------------|
| World Master | Exploration, maps, collisions, PNJ |
| Combat Master | Combat, bullet hell, patterns d'attaque |
| Systems Master | Architecture, UI, inventaire |
