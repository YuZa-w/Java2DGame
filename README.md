EPITALE est un jeu d'aventure RPG en 2D avec vue du dessus
où vous incarnez un héros qui doit sauver Valentine,
une étudiante d'Epitech kidnappée et transformée en monstre par le mystérieux Ludovaïk.

Installation
Prérequis

Java JDK 17+ (Télécharger)
Gradle (inclus via wrapper dans le projet)
IDE recommandé : IntelliJ IDEA ou Eclipse

Étapes d'installation

Cloner le dépôt

bashgit clone git@github.com:EpitechMscProPromo2028/T-JAV-501-PAR_26.git


Vérifier Java

bashjava -version
# Doit afficher Java 17 ou supérieur

Compiler le projet

bash./gradlew build

Lancer le jeu

bash./gradlew run
Importer dans IntelliJ IDEA

Ouvrir IntelliJ IDEA
File > Open et sélectionner le dossier du projet
Attendre l'indexation et le téléchargement des dépendances
Lancer via Lwjgl3Launcher.java (clic droit > Run)


📁 Structure du Projet
epitale/
├── core/                          # Logique principale du jeu
│   └── src/main/java/io.github.epitale/
│       ├── adapters/              # Adaptateurs et helpers
│       ├── core/                  # Classes core (Main, Game)
│       ├── dialogues/             # Système de dialogues
│       ├── entity/                # Entités (Player, NPC, Enemy)
│       ├── maps/                  # Gestion des maps Tiled
│       ├── screens/               # Écrans du jeu
│       │   ├── exploration/       # ExplorationScreen
│       │   ├── menu/              # MenuScreen
│       │   └── options/           # Sections d'options
│       │       ├── AudioSection
│       │       ├── ControlsSection
│       │       ├── ResolutionSection
│       │       ├── DialogueScreen
│       │       ├── FightScreen
│       │       ├── GameScreen
│       │       ├── OptionsScreen
│       │       └── PauseMenu
│       └── utils/                 # Utilitaires (GameState, Main)
├── lwjgl3/                        # Module de lancement desktop
│   └── src/main/java/
│       └── Lwjgl3Launcher.java    # Point d'entrée principal
├── assets/                        # Ressources du jeu
│   ├── maps/                      # Fichiers Tiled
│   ├── sprites/                   # Sprites
│   ├── tiles/                     # Tilesets
│   ├── sounds/                    # Effets sonores
│   └── music/                     # Musiques
├── test/                          # Tests unitaires
├── build.gradle                   # Config Gradle
└── README.md

Architecture Technique
Technologies Utilisées

Langage : Java 17+
Framework : LibGDX 1.12.0
Éditeur de maps : Tiled Map Editor
Build tool : Gradle

Design Patterns Implémentés

Gestion des écrans (Menu, Exploration, Combat)
Création des entités (Player, NPC, Enemy)
Managers globaux (GameState)
Système d'événements (combat, dialogues)


Tests
Lancer les tests
bash./gradlew test
Générer le rapport de couverture
bash./gradlew jacocoTestReport
Le rapport sera disponible dans build/reports/jacoco/test/html/index.html
Tests implémentés

Tests unitaires des entités (Player, Enemy)
Tests du système de combat
Tests du système d'inventaire
Tests de sauvegarde/chargement (JSON)


Documentation
Générer la Javadoc
bash./gradlew javadoc
La documentation sera générée dans build/docs/javadoc/
Documents disponibles

Game Design Document (GDD) - Conception complète du jeu
Diagrammes UML - Architecture et séquences
Guide de contribution


Équipe de Développement
Répartition des Rôles
RôleResponsabilités :
World MasterExploration, maps, collisions, PNJ Combat MasterCombat, bullet hell, patterns d'attaque Systems MasterArchitecture, UI, inventaire, moralité

Crédits
Inspirations

Undertale (Toby Fox) - Système de combat, moralité, narration
Omori - Atmosphère, pixel-art
EarthBound - Humour, univers moderne

Outils Utilisés

LibGDX - Framework de jeu
Tiled - Éditeur de maps



Problèmes Connus

Certaines collisions peuvent être imprécises sur les coins
Le système de sauvegarde ne gère pas encore les parties multiples
Les animations de combat peuvent saccader sur machines faibles


 Système d'exploration
 Combat au tour par tour + bullet hell
 Dialogues avec PNJ
 Système de moralité basique


 Système de quêtes secondaires
 Plus de zones (Forêt, Laboratoire)
 Achievements
 Amélioration de l'IA des boss


