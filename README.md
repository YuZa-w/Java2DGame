# Epitale

Jeu RPG 2D inspiré d'Undertale, fait en Java avec LibGDX. Tu joues Dasel, qui doit traverser l'Under pour sauver Valentine, kidnappée par le roi Ludovick.

---

## Lancer le jeu

**Prérequis :** Java 17+

```bash
git clone https://github.com/EpitechMscProPromo2028/T-JAV-501-PAR_26.git
cd T-JAV-501-PAR_26
./gradlew run
```

> Windows : `gradlew.bat run`

Gradle télécharge tout automatiquement au premier lancement.

---

## Contrôles

| Action | Touche |
|--------|--------|
| Se déplacer | Z / Q / S / D |
| Interagir / Parler | E |
| Pause | Échap |

Les touches sont modifiables dans **Options**.

---

## Ce qu'il y a dans le jeu

- **8 maps** à explorer avec transitions automatiques via les portes
- **Dialogues** avec des choix qui influencent les réponses
- **2 boss** à affronter : Felipe et le roi Ludovick
- **Combat bullet hell** : tu déplaces un cœur rouge pour esquiver les projectiles
- **Musique différente** sur chaque zone
- **Menu pause** accessible à tout moment avec Échap

---

## Structure du projet

```
core/src/main/java/   → tout le code du jeu
assets/
  maps/               → cartes .tmx (éditées avec Tiled)
  images/             → sprites des personnages et tilesets
  sounds/             → musiques (une par zone)
  dialogues.json      → tous les textes du jeu
```

---

## Commandes utiles

```bash
./gradlew run          # lancer le jeu
./gradlew test         # lancer les tests
./gradlew build        # compiler
```

---

## Stack technique

- Java 17
- LibGDX 1.12
- Gradle
- JUnit 5 + Mockito (tests)
- Tiled Map Editor (cartes)

---

## Équipe

Projet réalisé dans le cadre du module **T-JAV-501** à Epitech Paris (promo 2028).
