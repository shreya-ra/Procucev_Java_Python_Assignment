# Python speech service
Run with Python 3.10/3.11:
```bash
python -m venv venv
venv\Scripts\activate
pip install -r requirements.txt
set WHISPER_MODEL=tiny
uvicorn main:app --host 127.0.0.1 --port 8000
```
Health check: http://127.0.0.1:8000/health
First start downloads the Whisper model. Use `tiny` for quicker startup and lower resource use; `base` may improve accuracy if resources permit.
