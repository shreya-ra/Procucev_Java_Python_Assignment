package com.procucev.transcription.controller;
import com.procucev.transcription.model.Transcription;
import com.procucev.transcription.repository.TranscriptionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/transcriptions")
public class TranscriptionController {
 private final TranscriptionRepository repository;
 public TranscriptionController(TranscriptionRepository repository){this.repository=repository;}
 @GetMapping public List<Transcription> all(){return repository.findAllByOrderByCreatedAtDesc();}
 @GetMapping("/{id}") public ResponseEntity<Transcription> one(@PathVariable Long id){
  return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
 }
 @PostMapping public ResponseEntity<?> create(@RequestBody Map<String,String> body){
  String text=body.getOrDefault("transcript","").trim();
  if(text.isEmpty()) return ResponseEntity.badRequest().body(Map.of("error","Transcript cannot be empty"));
  Transcription t=new Transcription(); t.setTranscript(text); t.setLanguage(body.getOrDefault("language","unknown"));
  return ResponseEntity.ok(repository.save(t));
 }
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Map<String,String> body){
  return repository.findById(id).map(t->{
   String text=body.getOrDefault("transcript","").trim();
   if(text.isEmpty()) return ResponseEntity.badRequest().body(Map.of("error","Transcript cannot be empty"));
   t.setTranscript(text); return ResponseEntity.ok(repository.save(t));
  }).orElse(ResponseEntity.notFound().build());
 }
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  repository.deleteById(id); return ResponseEntity.ok(Map.of("message","Deleted"));
 }
}
