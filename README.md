# Fundouk: A prey-predator simulation 🐰🥕

[![English](https://img.shields.io/badge/Language-EN-blue.svg)](#english-version)
[![Français](https://img.shields.io/badge/Langue-FR-red.svg)](#version-française)

<img width="942" height="516" alt="image" src="https://github.com/user-attachments/assets/18e7c4a8-2ad2-4138-92fd-bc661617e1d4" />

Thanks to game_of_tim for his great designs!

## Choose your language / Choisissez votre langue 
* [🇬🇧 English Version](#english-header) 
* [🇫🇷 Version Française](#partie-francaise)

---

<a name="english-header"></a>
## 🇬🇧 English Quick Start

This is my first **Object-Oriented Programming (OOP)** project. I chose Java to build this prey-predator simulation because of my passion for modeling complex systems. <br>
Through this journey, I gained experience in:
* **Graphics:** Learning the basics of the **Processing** library for Java.
* **OOP Principles:** Applying **encapsulation and inheritance** to simulate biological entities.
* **Logic:** Implementing **State Machines** to model animal behaviors.
* **Physics:** Using **Vectors** for realistic movement and steering.
* **Optimization:** Managing **Delta Time** for consistent animations.

Feel free to dive into the code, I welcome any feedback that can help me improve. 😊

### 💻 What is a prey-predator simulation?

A prey-predator simulation models a world where multiple species interact. In this case, the ecosystem focuses on two main roles: Prey and Predators. <br>
Each entity follows specific biological constraints that dictate their State Machine. In this simple ecosystem, animals switch between four major behaviors:
* **Wandering:** The animal moves randomly through the environment.
* **Hunting / Feeding:** The animal actively seeks and consumes food to gain energy.
* **Mating / Reproducing:** The animal searches for a partner of the same species to ensure population growth.
* **Dying:** The animal is removed from the simulation (due to hunger, age, or being hunted).

The challenge lies in fine-tuning the simulation parameters (constants) to reach a steady state where the ecosystem thrives without collapsing.

### 🛠 Installation & Setup

This project requires **Java 17** (or higher).

#### 1. Get the source code
Clone the repository to your local machine:
```bash
git clone https://github.com/k1ratsu/fundouk-prey-predator-simulation.git
cd fundouk-prey-predator-simulation
```

#### 2. Build and Run
Ensure you are in the project's root directory before running these commands:

**Compile the source files:**
```bash
javac -cp "lib/*" -d bin src/animals/*.java src/world/*.java src/hud/*.java src/Main.java
```

**Execute the simulation:**
* On Windows:
  ```bash
  java -cp "lib/*;bin" Main
  ```
* On Linux / macOS:
  ```bash
  java -cp "lib/*:bin" Main
  ```
> ⚠️
> - Ensure the "lib" folder (containing the Processing core) is present in your working directory.
> - **Windows users:** Make sure the .dll files are present in the project root to avoid runtime errors.

### 🎮 How to interact

You can interact with the simulation in real-time using your mouse:
* **Left-Click:** Spawn a **Predator** at the cursor's position.
* **Right-Click:** Spawn a **Prey** at the cursor's position.
* **Click on an animal:** Displays a **status bubble** for 5 seconds showing detailed information about the selected entity (energy, state, age, etc.).

### ⚙️ Adjusting parameters

The simulation's balance depends on several variables (reproduction rates, hunger thresholds, movement speed). <br>
To tweak the ecosystem:
1. Open the [Animal.java](./src/animals/Animal.java#L36-L41) class.
2. Locate the Constants section at the beginning of the file.
3. Modify the values to your liking.
4. Important: You must recompile the project (see Installation & Setup) for the changes to take effect.

---

<a name="partie-francaise"></a>
## 🇫🇷 Bienvenue dans la simulation où les lapins dominent le monde

Ayant décidé d'apprendre la **Programmation Orientée Objet (POO)**, j'ai choisi de me lancer dans le Java. 
Puisque j'ai un certain attrait pour la modélisation de systèmes, plus ou moins complexes, mon choix de premier projet s'est naturellement porté sur une simulation proie-prédateur. <br>
A travers la confection de ce petit programme, j'ai pu découvrir : 
* **Les graphismes :** les bases de Processing, comment faire des animations simples...
* **Les grands principes de la POO :** appliquer **l'encapsulation et l'héritage** pour simuler différentes espèces.
* **Le fonctionnement de machines à états :** implémenter différents comportements dans mes agents.
* **La mécanique :** comment utiliser des **vecteurs de force** pour donner du mouvement à mes entités.
* **La gestion du temps :** le concept du **delta time** pour gérer les frames et contrôler la vitesse de mon monde.

### 💻 Qu'est-ce qu'une simulation proie-prédateur ?

Une simulation proie-prédateur est comme un monde où interagissent différentes espèces. 
Dans le cas ci-présent, il y a deux espèces animales : les proies (représentées par des carottes) et les prédateurs (représentés par des lapins).
Chacun d'eux adopte différents comportements pour survivre (manger, fuir...) dans le but de faire perdurer l'espèce (reproduction). 
La gestion de l'énergie se fait au travers d'un calcul simple lié à leur métabolisme respectif. 
L'équation de steering reprend le modèle de Craig Reynolds et l'ordre de priorités des tâches s'inspire de la pyramide de Maslow. <br>
Voici les quatre piliers de comportement de mes entités : 
* **Déplcaments :** L'animal se balade aléatoirement sur la carte.
* **Chasse / Alimentation :** L'animal part à la recherche d'une proie afin de regagner de l'énergie.
* **Conquête / Reproduction :** L'animal trouve un partenaire pour se reproduire avec lui. 
* **Mort :** L'animal meurt et disparait de la simulation (causes : faim, mangé, vieillesse). 

### 🛠️ Instructions d'installation

Ce projet fonctionne avec une version de Java 17 ou plus.

#### 1. Télécharger le code source
Pour cloner le dépôt distant sur votre machine :
```bash
git clone https://github.com/k1ratsu/fundouk-prey-predator-simulation.git
cd fundouk-prey-predator-simulation
```

#### 2. Compiler et Exécuter
Assurez-vous d'être à la racine du répertoire où le projet a été cloné.

**Compiler les fichiers sources :**
```bash
javac -cp "lib/*" -d bin src/animals/*.java src/world/*.java src/hud/*.java src/Main.java
```

**Executer la simulation :**
* Sur Windows:
  ```bash
  java -cp "lib/*;bin" Main
  ```
* Sur Linux / macOS:
  ```bash
  java -cp "lib/*:bin" Main
  ```
> ⚠️
> - Assurez-vous que le dossier "lib" (contenant la bilbiothèque Processing) est bien présent dans les fichiers téléchargés.
> - **Pour Windows :** Les fichiers .dll sont essentiels pour faire tourner la simulation sur votre carte graphique. 

### 🎮 Comment interagir

Vous pouvez interagir avec la simulation en temps réel avec votre souris :
* **Clic gauche :** Faire apparaître un **Prédateur** à la position du curseur.
* **Clic droit :** Faire apparaître une **Proie** à la position du curseur.
* **Clic sur un animal :** Affiche une **bulle d'informations** pendant 5 secondes, présentant différents attributs de l'animal choisi (énergie, état/tâche en cours, âge, etc.).

### ⚙️ Ajuster les paramètres

L'équilibre de l'écosystème dépend de plusieurs paramètres (taux de reproduction, faim, vitesse, etc). <br>
Pour modifier les propriétés des animaux :
1. Ouvrir la classe [Animal.java](./src/animals/Animal.java#L36-L41).
2. Trouver les constantes au début du fichier.
3. Modifier les valeurs selon vos envies du moment.
4. Important : Ne pas oublier de recompiler le tout (voir section "Instructions d'installation") pour que les changements prennent effet.

