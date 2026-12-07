# Assistant Intelligent d'Analyse de Protocoles Cliniques

Ce projet est un assistant intelligent basé sur l'IA générative pour analyser et structurer automatiquement les protocoles d'essais cliniques.

## Architecture

- **Backend** : Spring Boot (Java 17)
- **Base de données** : MySQL 8.0
- **Microservice IA** : FastAPI (Python) + Llama 3.2 (Ollama) + LangChain
- **Frontend** : Angular 21 + Bootstrap

## Fonctionnalités

- Upload de fichiers PDF
- Extraction de texte via PyMuPDF
- Analyse sémantique et extraction structurée (titre, phase, indication) via LLM
- Sauvegarde en base de données MySQL
- Interface web pour visualiser les résultats

## Installation

### Prérequis
- Java 17
- Maven
- Node.js / npm
- Python 3.10+
- MySQL 8.0
- Ollama (avec le modèle `llama3.2:3b`)

### Lancer le backend (Spring Boot)
```bash
cd clinical-assistant
./mvnw spring-boot:run
