import os, tempfile
from fastapi import FastAPI, UploadFile, File, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from faster_whisper import WhisperModel

app = FastAPI(title="Procucev Speech Recognition Service")
app.add_middleware(
    CORSMiddleware,
    allow_origins=[
        "http://localhost:8080",
        "https://procucev-java-backend.onrender.com"
    ],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)
MODEL_SIZE = os.getenv("WHISPER_MODEL", "small")
model = None

@app.on_event("startup")
def load_model():
    global model
    model = WhisperModel(MODEL_SIZE, device="cpu", compute_type="int8")

@app.get("/health")
def health():
    return {"status":"ok","service":"faster-whisper"}

@app.post("/transcribe")
async def transcribe(file: UploadFile = File(...)):
    suffix = ".wav"
    path = None
    try:
        data = await file.read()
        if not data:
            raise HTTPException(status_code=400, detail="Empty audio segment")
        with tempfile.NamedTemporaryFile(delete=False, suffix=suffix) as tmp:
            tmp.write(data); path=tmp.name
        segments, info = model.transcribe(
            path,
            beam_size=5,
            vad_filter=True,
            task="transcribe",
            condition_on_previous_text=True
            
        )
        text = " ".join(s.text.strip() for s in segments).strip()
        return {"text":text,"language":info.language or "unknown"}
    except HTTPException:
        raise
    except Exception as exc:
        raise HTTPException(status_code=500, detail=str(exc))
    finally:
        if path and os.path.exists(path): os.remove(path)
