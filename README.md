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
- [Captures d'écran](#️-captures-décran)
- [Installation](#-installation)
- [Structure du projet](#-structure-du-projet)
- [Compétences démontrées](#-compétences-démontrées)
- [Limites et perspectives](#-limites-et-perspectives)
- [Auteur](#-auteur)

## 📌 Présentation

Les protocoles d'essais cliniques sont des documents PDF longs et non structurés. Ce projet automatise leur lecture : l'utilisateur charge un PDF, le texte est extrait, puis un **modèle de langage (LLM) exécuté en local** en tire les informations clés (titre, phase, indication) sous forme structurée. Les résultats sont enregistrés en base de données et consultables dans une interface web.

L'utilisation d'un LLM local avec **Ollama** garantit que les documents ne quittent pas la machine, ce qui est important pour des données sensibles.

## 🏗️ Architecture

```mermaid
flowchart LR
    A[Frontend<br/>Angular + Bootstrap] -->|Upload PDF| B[Backend<br/>Spring Boot]
    B -->|Texte du PDF| C[Microservice IA<br/>FastAPI + LangChain]
    C -->|Prompt| D[Ollama<br/>Llama 3.2]
    D -->|Données structurées| C
    C -->|JSON| B
    B -->|Sauvegarde| E[(MySQL 8.0)]
    B -->|Résultats| A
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
- **Sauvegarde** des résultats dans MySQL
- **Interface web** pour visualiser et consulter les protocoles analysés
- **Documentation d'API** interactive avec Swagger

## 🖼️ Captures d'écran

<table>
  <tr>
    <td width="50%" valign="top">
      <b>1. Interface d'upload</b><br><br>
      <img src="image/interface.png" alt="Interface d'upload" width="100%"><br><br>
      Page d'accueil permettant de charger un protocole clinique au format PDF.
    </td>
    <td width="50%" valign="top">
      <b>2. Résultats de l'analyse</b><br><br>
      <img src="image/analyse.png" alt="Résultats de l'analyse" width="100%"><br><br>
      Informations extraites automatiquement du protocole : titre, phase et indication.
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <b>3. Tableau de bord</b><br><br>
      <img src="image/dashboard.png" alt="Tableau de bord" width="100%"><br><br>
      Vue d'ensemble des protocoles analysés et enregistrés en base de données.
    </td>
    <td width="50%" valign="top">
      <b>4. Modèle de langage (Ollama)</b><br><br>
      <img src="image/LLMs.png" alt="Modèles de langage" width="100%"><br><br>
      Modèle Llama 3.2 exécuté en local avec Ollama pour l'analyse sémantique.
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <b>5. Documentation de l'API (Swagger)</b><br><br>
      <img src="image/swagger.png" alt="Page Swagger" width="100%"><br><br>
      Documentation interactive des endpoints de l'API.
    </td>
    <td width="50%"></td>
  </tr>
</table>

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

> Au premier lancement, le téléchargement du modèle Llama peut prendre quelques minutes selon votre connexion.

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
- Conception d'une **API REST** documentée avec Swagger
- Persistance des données avec **MySQL**
- Développement d'une interface web avec **Angular** et Bootstrap

## ⚠️ Limites et perspectives

- Le projet est un **outil d'aide à l'analyse** : les informations extraites par le LLM doivent être vérifiées avant toute utilisation. Il ne remplace pas une relecture humaine.
- Un modèle de petite taille (3B) peut commettre des erreurs sur des documents longs ou complexes.
- **Perspectives** : extraction de champs supplémentaires (critères d'inclusion, durée, effectifs), évaluation de la précision sur un jeu de protocoles annotés, authentification des utilisateurs, déploiement avec Docker.

## 👤 Auteur

**Sylvain Kabange Mbuya** — Master 2 · [Profil GitHub](https://github.com/kabangesylvain-ui)