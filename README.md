<h1 align="center">🧬 Assistant Intelligent d'Analyse de Protocoles Cliniques</h1>

<p align="center">
  Assistant basé sur l'IA générative pour analyser et structurer automatiquement les protocoles d'essais cliniques
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Spring_Boot-Backend-6DB33F?logo=springboot&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/FastAPI-Python-009688?logo=fastapi&logoColor=white" alt="FastAPI">
  <img src="https://img.shields.io/badge/Angular-21-DD0031?logo=angular&logoColor=white" alt="Angular">
  <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Ollama-Llama_3.2-black" alt="Ollama">
</p>

---

## 📑 Sommaire

- [Présentation](#-présentation)
- [Architecture](#️-architecture)
- [Fonctionnalités](#-fonctionnalités)
- [Démonstration pas à pas](#️-démonstration-pas-à-pas)
- [API du microservice IA](#-api-du-microservice-ia)
- [Installation](#-installation)
- [Structure du projet](#-structure-du-projet)
- [Compétences démontrées](#-compétences-démontrées)
- [Limites et perspectives](#️-limites-et-perspectives)
- [Auteur](#-auteur)

## 📌 Présentation

Les protocoles d'essais cliniques sont des documents PDF longs et non structurés. Ce projet automatise leur lecture : l'utilisateur charge un PDF, le texte est extrait, puis un **modèle de langage (LLM) exécuté en local** en tire les informations clés (titre, phase, indication) sous forme structurée. Les résultats sont enregistrés en base de données et consultables dans une interface web.

L'utilisation d'un LLM local avec **Ollama** garantit que les documents ne quittent pas la machine, ce qui est important pour des données sensibles comme les protocoles cliniques.

## 🏗️ Architecture

```mermaid
flowchart LR
    A[Frontend<br/>Angular + Bootstrap] -->|1. Upload du PDF| B[Backend<br/>Spring Boot]
    B -->|2. PDF| C[Microservice IA<br/>FastAPI]
    C -->|3. Texte extrait<br/>PyMuPDF| C
    C -->|4. Prompt<br/>LangChain| D[Ollama<br/>Llama 3.2]
    D -->|5. Réponse| C
    C -->|6. JSON structuré| B
    B -->|7. Sauvegarde| E[(MySQL 8.0)]
    B -->|8. Résultats| A
```

| **Composant** | **Technologie** |
|---------------|-----------------|
| **Backend** | Spring Boot (Java 17) |
| **Base de données** | MySQL 8.0 |
| **Microservice IA** | FastAPI (Python), LangChain, PyMuPDF |
| **Modèle de langage** | Llama 3.2 (3B) via Ollama |
| **Frontend** | Angular 21, Bootstrap |

## 🚀 Fonctionnalités

- **Upload de fichiers PDF** depuis l'interface web
- **Extraction de texte** via PyMuPDF
- **Analyse sémantique** et extraction structurée (titre, phase, indication) par un LLM
- **Sauvegarde** des résultats dans MySQL, avec un statut de traitement
- **Interface web** pour visualiser et consulter les protocoles analysés
- **Documentation d'API** interactive avec Swagger (OpenAPI 3.1)

## 🖼️ Démonstration pas à pas

Les captures suivent le parcours réel d'un utilisateur, de l'ouverture de l'application jusqu'au résultat, puis montrent l'API et le modèle de langage en arrière-plan.

### Étape 1 : Interface d'accueil

<p align="center">
  <img src="image/interface.png" alt="Interface d'accueil" width="85%">
</p>

**Ce qu'on voit :** l'application à l'état initial. Un formulaire permet de choisir un fichier PDF et de lancer l'analyse avec le bouton « Analyser le PDF ». Le tableau « Protocoles analysés » est vide (colonnes ID, Titre, Phase, Indication, Fichier, Statut).

**Ce que ça démontre :** une interface Angular + Bootstrap simple et claire, pensée pour un usage direct : un seul geste, charger un PDF.

### Étape 2 : Analyse en cours

<p align="center">
  <img src="image/dashboard.png" alt="Analyse du PDF en cours" width="85%">
</p>

**Ce qu'on voit :** le fichier `protocole.pdf` est sélectionné, le bouton affiche un indicateur de chargement et un message prévient l'utilisateur que l'analyse peut prendre 1 à 2 minutes.

**Ce que ça démontre :** une bonne gestion de l'expérience utilisateur. Le LLM tourne en local sur la machine, donc le traitement est long, et l'interface informe clairement l'utilisateur au lieu de sembler bloquée.

### Étape 3 : Résultat de l'analyse

<p align="center">
  <img src="image/analyse.png" alt="Résultat de l'analyse" width="85%">
</p>

**Ce qu'on voit :** le protocole est analysé et apparaît dans le tableau :

| Champ | Valeur extraite |
|-------|-----------------|
| **Titre** | Évaluation de l'efficacité et de la sécurité du traitement expérimental « CardioZen » chez les patients atteints d'insuffisance cardiaque chronique |
| **Phase** | Phase III |
| **Indication** | Insuffisance cardiaque chronique (NYHA II-III) |
| **Fichier** | `protocole.pdf` |
| **Statut** | Complet |

**Ce que ça démontre :** le pipeline complet fonctionne de bout en bout. Un PDF non structuré est transformé en données structurées (titre, phase, indication) puis enregistré, avec un statut de suivi. Le modèle a même repéré la classification NYHA II-III, un détail clinique précis.

### Étape 4 : Documentation de l'API (Swagger)

<p align="center">
  <img src="image/swagger.png" alt="Documentation Swagger de l'API" width="85%">
</p>

**Ce qu'on voit :** la documentation interactive générée automatiquement par FastAPI (« Clinical Assistant AI API », version 0.1.0, OpenAPI 3.1). Elle expose trois endpoints : `GET /health`, `POST /parse-pdf` et `POST /extract-info`, ainsi que les schémas de données (`ProtocolInfo`, `HTTPValidationError`, etc.).

**Ce que ça démontre :** une API REST propre, typée et documentée, avec un endpoint de santé pour la supervision. Chaque brique du microservice peut être testée indépendamment.

### Étape 5 : Test du modèle de langage via l'API

<p align="center">
  <img src="image/LLMs.png" alt="Test de l'endpoint extract-info" width="85%">
</p>

**Ce qu'on voit :** un test de l'endpoint `POST /extract-info` sur `localhost:8000`. On envoie une phrase brute : *« Étude randomisée en double aveugle pour évaluer l'efficacité du traitement X chez des patients atteints de diabète de type 2. Phase III. »* Le serveur (uvicorn) répond avec le code **200** et un JSON structuré :

```json
{
  "title": "Efficacité du traitement X chez des patients atteints de diabète de type 2",
  "phase": "Phase III",
  "indication": "diabète de type 2"
}
```

**Ce que ça démontre :** le LLM local (Llama 3.2 via Ollama) ne fait pas que copier du texte : il le **reformule** et le **normalise** en trois champs exploitables, dans un format JSON fiable. C'est le cœur de l'extraction structurée.

## 🔌 API du microservice IA

| Méthode | Endpoint | Rôle |
|---------|----------|------|
| `GET` | `/health` | Vérifier que le service est opérationnel |
| `POST` | `/parse-pdf` | Extraire le texte d'un fichier PDF (PyMuPDF) |
| `POST` | `/extract-info` | Extraire titre, phase et indication d'un texte avec le LLM (schéma `ProtocolInfo`) |

La documentation interactive est disponible sur http://localhost:8000/docs une fois le microservice lancé.

## 🔧 Installation

### Prérequis

- Java 17
- Maven
- Node.js et npm
- Python 3.10 ou supérieur
- MySQL 8.0
- [Ollama](https://ollama.com/) avec le modèle `llama3.2:3b`

### 1. Cloner le dépôt

```bash
git clone https://github.com/kabangesylvain-ui/clinical-assistant-ai.git
cd clinical-assistant-ai
```

### 2. Préparer la base de données MySQL

```sql
CREATE DATABASE clinical_assistant CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Renseignez ensuite vos identifiants MySQL dans le fichier `application.properties` du backend :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clinical_assistant
spring.datasource.username=votre_utilisateur
spring.datasource.password=votre_mot_de_passe
```

### 3. Installer le modèle Llama 3.2 avec Ollama

```bash
ollama pull llama3.2:3b
ollama serve
```

### 4. Lancer le microservice IA (FastAPI)

```bash
cd ai-service
python -m venv .venv

# Windows (Git Bash)
source .venv/Scripts/activate
# macOS / Linux
source .venv/bin/activate

pip install -r requirements.txt
uvicorn main:app --reload --port 8000
```

### 5. Lancer le backend (Spring Boot)

```bash
cd clinical-assistant
./mvnw spring-boot:run
```

### 6. Lancer le frontend (Angular)

```bash
cd frontend
npm install
npm start
```

L'interface est accessible à l'adresse http://localhost:4200.

> Au premier lancement, le téléchargement du modèle Llama peut prendre quelques minutes selon votre connexion. L'analyse d'un PDF prend ensuite 1 à 2 minutes, car le modèle s'exécute en local.

## 📁 Structure du projet

```
clinical-assistant-ai/
├── clinical-assistant/   # Backend Spring Boot (API REST, accès MySQL)
├── ai-service/           # Microservice FastAPI (extraction PDF + LLM)
├── frontend/             # Application Angular
├── image/                # Captures d'écran du README
└── README.md
```

## 🎯 Compétences démontrées

- Architecture **microservices** : Spring Boot, FastAPI et Angular communiquant entre eux
- Intégration d'un **LLM local** (Llama 3.2 via Ollama) avec **LangChain**
- **Extraction d'informations structurées** à partir de documents PDF non structurés
- Conception d'une **API REST** typée et documentée avec Swagger / OpenAPI
- Persistance des données avec **MySQL**
- Développement d'une interface web avec **Angular** et Bootstrap, avec gestion des états de chargement
- Souci de la **confidentialité** : traitement local, sans envoi de données à un service externe

## ⚠️ Limites et perspectives

**Limites**

- Le projet est un **outil d'aide à l'analyse** : les informations extraites par le LLM doivent être vérifiées avant toute utilisation. Il ne remplace pas une relecture humaine.
- Un modèle de petite taille (3B) peut commettre des erreurs sur des documents longs ou complexes, ou mélanger les langues dans un titre extrait.
- L'analyse prend 1 à 2 minutes, car le modèle s'exécute en local.

**Perspectives**

- Extraction de champs supplémentaires (critères d'inclusion, durée, effectifs)
- Évaluation de la précision sur un jeu de protocoles annotés
- Authentification des utilisateurs
- Déploiement avec Docker
- Modèle plus performant ou accélération GPU pour réduire le temps d'analyse

## 👤 Auteur

**Sylvain Kabange Mbuya** — Master 2 · [Profil GitHub](https://github.com/kabangesylvain-ui)
