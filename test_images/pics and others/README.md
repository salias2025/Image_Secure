# ImageSecure

**Projet POO & Java – L2 Informatique – Année universitaire 2026-2027**

## 1. Membres du projet

- **HAMMOUTENE Saliha**
- **REBAH Katia**

**Groupe de TD :**  A
**Numéro de l'équipe projet :

## 2. Présentation du projet

ImageSecure est une application Java permettant d'explorer des fichiers images aux formats PNG et JPEG, d'extraire leurs métadonnées et d'utiliser la stéganographie pour dissimuler ou extraire des messages secrets dans les images.

L'application propose deux modes d'utilisation :

- **CLI (Command Line Interface)** : utilisation depuis le terminal.
- **GUI (Graphical User Interface)** : utilisation à travers une interface graphique.

## 3. Fonctionnalités principales

### Gestion des images et des métadonnées

- Exploration récursive d'un dossier et de ses sous-dossiers.
- Filtrage des fichiers PNG et JPEG.
- Vérification des extensions et des types MIME.
- Extraction des principales métadonnées des images.
- Affichage des dimensions, de la transparence et des informations EXIF disponibles.
- Affichage des informations des fichiers : format, taille et date de modification.

### Stéganographie

- Dissimulation d'un message ASCII dans une image compatible.
- Extraction d'un message précédemment dissimulé.
- Utilisation de marqueurs de début et de fin pour identifier le message caché.

### Interface graphique

- Exploration des images d'un dossier.
- Affichage des images et de leurs métadonnées.
- Dissimulation d'un message dans une image.
- Extraction d'un message caché.
- Conservation de l'historique des images utilisées pour la stéganographie entre les exécutions.

## 4. Structure du projet

Le projet est organisé en plusieurs packages :

- `model` : représentation des fichiers images et de leurs métadonnées.
- `scanner` : exploration des dossiers et filtrage des fichiers images.
- `metadata` : extraction des métadonnées.
- `steganography` : dissimulation et extraction des messages.
- `cli` : gestion de l'interface en ligne de commande.
- `gui` : gestion de l'interface graphique.
- `gui.components` : composants graphiques réutilisables.

## 5. Prérequis

- Java SE 25.
- Une image PNG ou JPEG pour tester les fonctionnalités.
- Une image compatible avec la stéganographie, possédant une composante alpha.

## 6. Exécution de l'application

Les deux versions de l'application sont fournies sous forme de fichiers JAR.

### Mode console (CLI)

Lancement :

```bash
java -jar cli.jar
```

Afficher l'aide :

```bash
java -jar cli.jar -h
```

Explorer un dossier :

```bash
java -jar cli.jar -d .
```

Analyser un fichier image :

```bash
java -jar cli.jar -f photo.jpeg
```

Cacher un message :

```bash
java -jar cli.jar -f image.png -s "Message secret"
```

Extraire un message :

```bash
java -jar cli.jar -f image.png -e
```

### Mode graphique (GUI)

Lancement :

```bash
java -jar gui.jar
```

## 7. Documentation

La documentation technique du projet est fournie sous forme de Javadoc. Elle permet de consulter la description des classes, des attributs, des constructeurs et des méthodes de l'application.

Pour la consulter, ouvrir le fichier `index.html` situé dans le dossier `doc` avec un navigateur web.

## 8. Livrables

Le projet comprend :

- Les fichiers sources Java.
- Le fichier `cli.jar`.
- Le fichier `gui.jar`.
- La documentation Javadoc.
- Le rapport de projet au format DOCX  et PDF.
- une video de demonstration
