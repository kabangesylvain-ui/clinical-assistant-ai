<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:134e5e,100:71b280&height=200&section=header&text=Clinical%20Assistant%20AI&fontSize=50&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Analyse%20automatique%20de%20protocoles%20d%27essais%20cliniques%20par%20IA%20g%C3%A9n%C3%A9rative&descSize=18&descAlignY=60" alt="Bannière Clinical Assistant AI" width="100%">

<img src="https://readme-typing-svg.herokuapp.com?font=Fira+Code&weight=600&size=20&pause=1200&color=2E8B57&center=true&vCenter=true&width=780&lines=Un+PDF+de+protocole+clinique+%E2%86%92+des+donn%C3%A9es+structur%C3%A9es;LLM+Llama+3.2+ex%C3%A9cut%C3%A9+100%25+en+local+(Ollama);Spring+Boot+%C2%B7+FastAPI+%C2%B7+Angular+%C2%B7+MySQL;Confidentialit%C3%A9+des+documents+garantie+par+conception" alt="Texte animé">

<br>

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-Backend-6DB33F?logo=springboot&logoColor=white)
![FastAPI](https://img.shields.io/badge/FastAPI-Python-009688?logo=fastapi&logoColor=white)
![Angular](https://img.shields.io/badge/Angular-21-DD0031?logo=angular&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white)
![Ollama](https://img.shields.io/badge/Ollama-Llama_3.2-000000)
![LangChain](https://img.shields.io/badge/LangChain-LLM-1C3C3C)

**Projet Master 2 · Data Science · IA générative appliquée à la santé**

*Transformer un protocole d'essai clinique non structuré en informations exploitables, sans que le document quitte la machine.*

</div>

---

> **En 30 secondes.** Une application web en architecture **microservices** : l'utilisateur charge un **PDF de protocole clinique**, un modèle de langage **local** (Llama 3.2 via Ollama) en extrait le **titre**, la **phase** et l'**indication**, puis les résultats sont enregistrés dans **MySQL** et affichés dans une interface **Angular**. Aucune donnée n'est envoyée à un service externe.

---

## 📑 Table des matières

| | Section | | Section |
|---|---------|---|---------|
| 1 | [Contexte et objectif](#-contexte-et-objectif) | 8 | [Analyse critique](#-analyse-critique) |
| 2 | [Le problème central](#-le-problème-central) | 9 | [Installation](#-installation) |
| 3 | [Description du projet](#-description-du-projet) | 10 | [Structure du projet](#-structure-du-projet) |
| 4 | [Architecture](#️-architecture) | 11 | [Technologies](#-technologies) |
| 5 | [Démonstration commentée](#-démonstration-commentée) | 12 | [Compétences démontrées](#-compétences-démontrées) |
| 6 | [API du microservice IA](#-api-du-microservice-ia) | 13 | [Limites et perspectives](#-limites-et-perspectives) |
| 7 | [Ce que les captures démontrent](#-ce-que-les-captures-démontrent) | | |

---

## 🎯 Contexte et objectif

Les protocoles d'essais cliniques sont des documents PDF **longs et non structurés**. Pour les comparer, les classer ou les enregistrer dans un système d'information, quelqu'un doit les lire et recopier à la main les informations essentielles : titre de l'étude, phase de l'essai, pathologie visée. C'est lent, répétitif et source d'erreurs.

**Objectif :** automatiser cette lecture. À partir d'un PDF, produire des **données structurées** enregistrées en base et consultables dans une interface web, avec un modèle de langage qui reste **sous le contrôle de l'utilisateur** (exécution locale).

| # | Objectif spécifique |
|---|---------------------|
| 1 | Permettre le dépôt d'un protocole au format PDF depuis une interface simple |
| 2 | Extraire le texte du PDF de façon fiable |
| 3 | Faire extraire par un LLM trois champs : titre, phase, indication |
| 4 | Enregistrer les résultats en base avec un statut de traitement |
| 5 | Afficher les protocoles analysés dans un tableau consultable |
| 6 | Exposer le service IA derrière une API REST typée et documentée |
| 7 | Garantir que les documents ne quittent pas la machine |

## 🧩 Le problème central

> **Comment extraire de façon fiable des informations structurées à partir de documents cliniques non structurés, en utilisant un modèle de langage, sans envoyer ces documents sensibles à un service externe ?**

| Difficulté | Pourquoi c'est difficile | Réponse apportée |
|------------|--------------------------|------------------|
| **Documents non structurés** | Un PDF n'a pas de champs : le titre et la phase sont noyés dans le texte | Extraction du texte (PyMuPDF), puis extraction sémantique par LLM |
| **Sortie exploitable** | Un LLM répond en texte libre, difficile à stocker | Réponse contrainte à un schéma de données (`ProtocolInfo`) au format JSON |
| **Confidentialité** | Un protocole clinique est un document sensible | LLM exécuté **en local** avec Ollama : rien ne sort de la machine |
| **Coût** | Les API de LLM sont facturées à l'usage | Modèle libre `llama3.2:3b`, aucun coût d'inférence |
| **Intégration** | Un script isolé n'est pas un produit | Architecture en services : backend, microservice IA, interface, base de données |
| **Fiabilité** | Un petit modèle peut se tromper | Statut de traitement, relecture humaine prévue, limites documentées |

## 📖 Description du projet

L'application est composée de **quatre briques** qui communiquent entre elles :

| Brique | Rôle | Technologie |
|--------|------|-------------|
| **Frontend** | Dépôt du PDF, affichage des résultats | Angular, Bootstrap |
| **Backend** | Orchestration, API REST, persistance | Spring Boot (Java 17) |
| **Microservice IA** | Extraction du texte, appel du LLM, mise en forme JSON | FastAPI, LangChain, PyMuPDF |
| **Modèle de langage** | Compréhension du texte et extraction des champs | Llama 3.2 (3B) via Ollama |
| **Base de données** | Stockage des protocoles analysés | MySQL 8.0 |

Le choix d'un **microservice Python dédié à l'IA** est volontaire : l'écosystème IA (LangChain, PyMuPDF, Ollama) est en Python, tandis que l'application métier est en Java. Chaque brique peut évoluer ou être remplacée indépendamment.

## 🏗️ Architecture

```mermaid
sequenceDiagram
    actor U as Utilisateur
    participant F as Frontend<br/>Angular
    participant B as Backend<br/>Spring Boot
    participant A as Microservice IA<br/>FastAPI
    participant O as Ollama<br/>Llama 3.2
    participant D as MySQL

    U->>F: Dépose protocole.pdf
    F->>B: Upload du PDF
    B->>A: Envoi du PDF
    A->>A: Extraction du texte (PyMuPDF)
    A->>O: Prompt (LangChain)
    O-->>A: Titre, phase, indication
    A-->>B: JSON structuré
    B->>D: Enregistrement + statut
    B-->>F: Résultats
    F-->>U: Tableau des protocoles analysés
```

## 📸 Démonstration commentée

Les captures suivent le parcours réel d'un utilisateur : **ouverture → analyse en cours → résultat**, puis l'**API** et le **test du modèle**. Chacune est expliquée : ce qu'on **observe**, ce que ça **démontre**.

### Étape 1 · Interface d'accueil

<p align="center">
  <img src="image/interface.png" alt="Interface d'accueil" width="90%">
</p>

| | |
|---|---|
| 👁️ **Observation** | L'application à l'état initial. Le titre « Assistant Intelligent d'Analyse de Protocoles Cliniques », une carte bleue avec un sélecteur de fichier (« Aucun fichier choisi ») et un bouton vert **« Analyser le PDF »**. En dessous, la carte grise « Protocoles analysés » est **vide**, avec ses six colonnes : ID, Titre, Phase, Indication, Fichier, Statut. |
| 🧠 **Interprétation** | Le parcours tient en **un seul geste** : choisir un fichier, cliquer. Les colonnes du tableau annoncent d'emblée **ce que le système sait extraire** (titre, phase, indication) et le suivi de traitement (statut). C'est une interface pensée pour un utilisateur non technique. |
| 🎓 **Compétence** | Développement front-end Angular + Bootstrap |

### Étape 2 · Analyse en cours

<p align="center">
  <img src="image/dashboard.png" alt="Analyse du PDF en cours" width="90%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Le fichier `protocole.pdf` est sélectionné. Le bouton affiche un **indicateur de chargement** et un message : *« Analyse du PDF en cours... (cela peut prendre 1 à 2 minutes) »*. Le tableau est toujours vide. |
| 🧠 **Interprétation** | Le LLM s'exécute **en local, sur la machine**, donc le traitement est lent. Plutôt que de laisser l'interface sembler bloquée, le message annonce l'ordre de grandeur de l'attente. C'est une **bonne gestion de l'expérience utilisateur**, et une conséquence directe du choix de la confidentialité : la latence est le prix à payer d'un traitement 100 % local. |
| 🎓 **Compétence** | Gestion des états de chargement, arbitrage confidentialité / performance |

### Étape 3 · Résultat de l'analyse

<p align="center">
  <img src="image/analyse.png" alt="Résultat de l'analyse" width="90%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Le protocole analysé apparaît dans le tableau, avec un badge vert **« Complet »**. |

| Champ | Valeur extraite (lue sur la capture) |
|-------|--------------------------------------|
| **ID** | 1 |
| **Titre** | *Evaluating l'efficacité et la sécurité du traitement expérimental « CardioZen » chez les patients atteints d'insuffisance cardiaque chronique.* |
| **Phase** | Phase III |
| **Indication** | Insuffisance cardiaque chronique (NYHA II-III) |
| **Fichier** | `protocole.pdf` |
| **Statut** | Complet |

| | |
|---|---|
| 🧠 **Interprétation** | Le pipeline fonctionne **de bout en bout** : un PDF non structuré devient une ligne de base de données avec trois champs exploitables. Le modèle a repéré un détail clinique précis, la **classification NYHA II-III** (gravité de l'insuffisance cardiaque). Le protocole de test semble fictif (« CardioZen »). **Un défaut est visible :** le titre commence par l'anglais « Evaluating » avant de continuer en français, un mélange de langues typique d'un petit modèle (voir l'analyse critique). |
| 🎓 **Compétence** | Extraction d'informations structurées avec un LLM, persistance en base |

### Étape 4 · Documentation de l'API (Swagger)

<p align="center">
  <img src="image/swagger.png" alt="Documentation Swagger de l'API" width="90%">
</p>

| | |
|---|---|
| 👁️ **Observation** | La documentation interactive générée automatiquement par FastAPI : **« Clinical Assistant AI API »**, version 0.1.0, norme OAS 3.1. Trois endpoints : `GET /health` (Health Check), `POST /parse-pdf` (Parse Pdf) et `POST /extract-info` (Extract Info). Quatre schémas de données : `Body_parse_pdf_parse_pdf_post`, `HTTPValidationError`, `ProtocolInfo` et `ValidationError`. |
| 🧠 **Interprétation** | Le microservice IA est une **API propre, typée et documentée**. L'endpoint `/health` permet de superviser le service. Le schéma `ProtocolInfo` est la **garantie du format de sortie** : c'est lui qui force le modèle à rendre trois champs précis plutôt qu'un texte libre. Les deux étapes (extraction du texte, puis extraction sémantique) sont **séparées en deux endpoints** et peuvent être testées indépendamment. |
| 🎓 **Compétence** | Conception d'API REST, OpenAPI, validation de schéma |

### Étape 5 · Test du modèle de langage

<p align="center">
  <img src="image/LLMs.png" alt="Test de l'endpoint extract-info" width="90%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Un test de `POST /extract-info` exécuté depuis Swagger, sur `localhost:8000`. Le texte envoyé : *« Étude randomisée en double aveugle pour évaluer l'efficacité du traitement X chez des patients atteints de diabète de type 2. Phase III. »* Le serveur (uvicorn) répond avec le code **200** et un JSON. |

```json
{
  "title": "Efficacité du traitement X chez des patients atteints de diabète de type 2",
  "phase": "Phase III",
  "indication": "diabète de type 2"
}
```

| | |
|---|---|
| 🧠 **Interprétation** | Le modèle ne se contente pas de copier le texte : il **reformule** le titre (« Efficacité du traitement X… »), **normalise** la phase (« Phase III ») et **isole** l'indication (« diabète de type 2 »). La réponse est **valide pour le schéma** : c'est le cœur de l'extraction structurée. Ce test est fait sur une phrase courte et propre : il valide le mécanisme, pas la performance sur un vrai protocole de plusieurs dizaines de pages. Les en-têtes de réponse montrent un serveur **uvicorn** avec CORS activé, ce qui permet au frontend Angular d'appeler l'API depuis un autre port. |
| 🎓 **Compétence** | Intégration d'un LLM local (Ollama, LangChain), sortie structurée |

## 🔌 API du microservice IA

| Méthode | Endpoint | Rôle |
|---------|----------|------|
| `GET` | `/health` | Vérifier que le service est opérationnel |
| `POST` | `/parse-pdf` | Extraire le texte d'un fichier PDF (PyMuPDF) |
| `POST` | `/extract-info` | Extraire titre, phase et indication d'un texte avec le LLM (schéma `ProtocolInfo`) |

La documentation interactive est disponible sur http://localhost:8000/docs une fois le microservice lancé.

## ✅ Ce que les captures démontrent

| Capacité | Illustrée par |
|----------|---------------|
| Interface simple, utilisable sans formation | Étape 1 |
| Gestion de l'attente liée à un LLM local | Étape 2 |
| Pipeline complet : PDF → données structurées → base | Étape 3 |
| Extraction d'un détail clinique précis (NYHA II-III) | Étape 3 |
| API REST typée, documentée, supervisable | Étape 4 |
| Sortie du LLM contrainte par un schéma | Étapes 4 et 5 |
| Reformulation et normalisation par le modèle | Étape 5 |
| Architecture en services indépendants | Étapes 4 et 5 |

## 🔬 Analyse critique

Un projet d'IA appliquée à la santé doit montrer **où il peut se tromper**. Voici les défauts observés sur les captures, avec la cause probable et le correctif prévu.

| Constat | Où | Cause probable | Correctif prévu |
|---------|-----|----------------|-----------------|
| **Mélange de langues** dans le titre (« Evaluating l'efficacité… ») | Étape 3 | Un petit modèle (3B) tient mal la consigne de langue | Consigne de langue explicite dans le prompt, exemples (few-shot), vérification automatique |
| **Texte envoyé dans l'URL** : `POST /extract-info?text=…` | Étape 5 | Le paramètre `text` est déclaré en *query string* et non dans le corps de la requête | Passer le texte dans le **corps JSON** : une URL a une longueur limitée et un vrai protocole la dépasserait |
| **Test sur une phrase courte** | Étape 5 | Validation rapide du mécanisme | Tester sur de vrais protocoles complets, avec découpage du texte (chunking) |
| **Aucune mesure de précision** | Ensemble | Évaluation qualitative uniquement | Jeu de protocoles annotés, mesure de l'exactitude par champ |
| **Latence de 1 à 2 minutes** | Étape 2 | Modèle exécuté en local, sans GPU | Modèle plus léger, quantification, ou accélération GPU |
| **Titre d'interface incohérent** (« Uploader » / « Téléverser ») | Étapes 1 et 2 | Deux versions de l'interface | Harmoniser les libellés et refaire la capture |
| **Statut unique visible** (« Complet ») | Étape 3 | Un seul cas testé | Documenter les autres statuts (en cours, erreur) et leur affichage |

> Ces défauts sont **assumés et documentés**. Ils justifient la mention « outil d'aide, relecture humaine requise » dans la section Limites.

## 🚀 Installation

### Prérequis

- Java 17
- Maven
- Node.js et npm
- Python 3.10 ou supérieur
- MySQL 8.0
- [Ollama](https://ollama.com/) avec le modèle `llama3.2:3b`

<details open>
<summary><b>📦 Étapes d'installation</b></summary>

**1. Cloner le dépôt**

```bash
git clone https://github.com/kabangesylvain-ui/clinical-assistant-ai.git
cd clinical-assistant-ai
```

**2. Préparer la base de données MySQL**

```sql
CREATE DATABASE clinical_assistant CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Renseigner ensuite vos identifiants MySQL dans le fichier `application.properties` du backend :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clinical_assistant
spring.datasource.username=votre_utilisateur
spring.datasource.password=votre_mot_de_passe
```

> Ne versionnez jamais vos vrais identifiants : utilisez des variables d'environnement ou un fichier ignoré par Git.

**3. Installer le modèle Llama 3.2 avec Ollama**

```bash
ollama pull llama3.2:3b
ollama serve
```

**4. Lancer le microservice IA (FastAPI)**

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

**5. Lancer le backend (Spring Boot)**

```bash
cd clinical-assistant
./mvnw spring-boot:run
```

**6. Lancer le frontend (Angular)**

```bash
cd frontend
npm install
npm start
```

L'interface est accessible à l'adresse http://localhost.

</details>

<details>
<summary><b>🛠️ Dépannage</b></summary>

| Problème | Piste |
|----------|-------|
| L'analyse échoue ou ne répond pas | Vérifier qu'Ollama est lancé (`ollama serve`) et que le modèle est téléchargé (`ollama list`) |
| Erreur de connexion à la base | Vérifier que MySQL est démarré et que la base `clinical_assistant` existe |
| Le frontend n'atteint pas l'API | Vérifier que le microservice et le backend sont lancés, et les ports utilisés |
| Première analyse très longue | Normal : Ollama charge le modèle en mémoire au premier appel |

</details>

> Au premier lancement, le téléchargement du modèle Llama peut prendre quelques minutes selon votre connexion. L'analyse d'un PDF prend ensuite 1 à 2 minutes, car le modèle s'exécute en local.

## 📁 Structure du projet

<details>
<summary><b>Afficher l'arborescence</b></summary>

```
clinical-assistant-ai/
├── clinical-assistant/   # Backend Spring Boot (API REST, accès MySQL)
├── ai-service/           # Microservice FastAPI (extraction PDF + LLM)
├── frontend/             # Application Angular
├── image/                # Captures d'écran du README
└── README.md
```

</details>

## 🧰 Technologies

| Domaine | Outils |
|---------|--------|
| **Backend** | Java 17, Spring Boot, Maven |
| **Microservice IA** | Python, FastAPI, LangChain, PyMuPDF |
| **Modèle de langage** | Llama 3.2 (3B) via Ollama |
| **Frontend** | Angular, Bootstrap |
| **Base de données** | MySQL 8.0 |
| **Documentation d'API** | Swagger / OpenAPI 3.1 |

## 🏆 Compétences démontrées

- Architecture **microservices** : Spring Boot, FastAPI et Angular qui communiquent entre eux
- Intégration d'un **LLM local** (Llama 3.2 via Ollama) avec **LangChain**
- **Extraction d'informations structurées** à partir de documents PDF non structurés
- Conception d'une **API REST** typée et documentée (Swagger / OpenAPI)
- Persistance des données avec **MySQL** et suivi d'un statut de traitement
- Développement d'une interface **Angular** avec gestion des états de chargement
- **Confidentialité par conception** : traitement local, aucun envoi de données à un service externe
- **Esprit critique** : limites du modèle identifiées et documentées

## 🚧 Limites et perspectives

**Limites**

- C'est un **outil d'aide à l'analyse** : les informations extraites par le LLM doivent être **vérifiées par un humain** avant toute utilisation. Il ne remplace pas une relecture.
- Un modèle de petite taille (3B) peut se tromper sur des documents longs ou complexes, ou mélanger les langues (visible dans le titre de l'étape 3).
- L'analyse prend 1 à 2 minutes, car le modèle s'exécute en local.
- Le projet n'a pas encore fait l'objet d'une **mesure de précision** sur un jeu de protocoles annotés.

**Perspectives**

- Évaluer la précision de chaque champ sur un corpus de protocoles annotés
- Passer le texte dans le corps JSON de la requête plutôt que dans l'URL
- Extraire des champs supplémentaires (critères d'inclusion, durée, effectifs)
- Imposer la langue de sortie et valider automatiquement le format
- Ajouter l'authentification des utilisateurs
- Déploiement complet avec Docker Compose
- Modèle plus performant ou accélération GPU pour réduire le temps d'analyse

---

<div align="center">

### 👤 Auteur

**Sylvain Kabange Mbuya** · Master 2 Data Science

[![GitHub](https://img.shields.io/badge/GitHub-kabangesylvain--ui-181717?logo=github)](https://github.com/kabangesylvain-ui)

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:71b280,100:134e5e&height=100&section=footer" alt="" width="100%">

</div>
