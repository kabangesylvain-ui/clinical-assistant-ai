from fastapi import FastAPI, UploadFile, File
from fastapi.middleware.cors import CORSMiddleware
import fitz  # PyMuPDF
from pydantic import BaseModel
from langchain_ollama import OllamaLLM
from langchain_core.prompts import PromptTemplate
from langchain_core.output_parsers import JsonOutputParser

app = FastAPI(title="Clinical Assistant AI API")

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

# Initialisation du modèle Ollama
llm = OllamaLLM(model="llama3.2:3b")

class ProtocolInfo(BaseModel):
    title: str
    phase: str
    indication: str

@app.get("/health")
def health_check():
    return {"status": "AI Service is running"}

@app.post("/parse-pdf")
async def parse_pdf(file: UploadFile = File(...)):
    contents = await file.read()
    doc = fitz.open(stream=contents, filetype="pdf")

    full_text = ""
    for page in doc:
        full_text += page.get_text()
    doc.close()

    # On renvoie UNIQUEMENT le texte brut (sans JSON)
    return full_text

@app.post("/extract-info", response_model=ProtocolInfo)
async def extract_info(text: str):
    # On limite le texte à 6000 caractères pour que le LLM ne soit pas trop lent
    text_limited = text[:6000]

    template = """
    Tu es un assistant expert en recherche clinique. 
    Voici le texte d'un protocole d'essai clinique :
    
    {text}
    
    Extrais les informations suivantes et réponds UNIQUEMENT avec un objet JSON valide, sans aucun autre texte autour, sans balises Markdown :
    - title : Le titre exact de l'étude.
    - phase : La phase de l'étude (ex: Phase I, Phase II, etc.).
    - indication : La maladie ou pathologie ciblée.
    """

    prompt = PromptTemplate.from_template(template)
    chain = prompt | llm

    try:
        response = chain.invoke({"text": text_limited})

        clean_response = response.strip()
        if clean_response.startswith("```json"):
            clean_response = clean_response[7:]
        if clean_response.endswith("```"):
            clean_response = clean_response[:-3]
        clean_response = clean_response.strip()

        parser = JsonOutputParser(pydantic_object=ProtocolInfo)
        parsed_response = parser.parse(clean_response)

        # --- CORRECTION : Nettoyer les clés (supprimer les espaces) ---
        cleaned_response = {k.strip(): v for k, v in parsed_response.items()}

        # Vérifier que les clés existent, sinon mettre une valeur par défaut
        if 'title' not in cleaned_response:
            cleaned_response['title'] = 'Titre non trouvé'
        if 'phase' not in cleaned_response:
            cleaned_response['phase'] = 'Phase inconnue'
        if 'indication' not in cleaned_response:
            cleaned_response['indication'] = 'Indication inconnue'

        return cleaned_response
    except Exception as e:
        print(f"Erreur LLM : {e}")
        return {
            "title": "Erreur d'extraction",
            "phase": "Inconnue",
            "indication": "Inconnue"
        }