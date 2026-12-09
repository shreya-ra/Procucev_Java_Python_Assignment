package com.procucev.transcription.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="transcriptions")
public class Transcription {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, columnDefinition="TEXT") private String transcript;
 private String language;
 private LocalDateTime createdAt;
 @PrePersist public void onCreate(){ if(createdAt==null) createdAt=LocalDateTime.now(); }
 public Long getId(){return id;} public String getTranscript(){return transcript;}
 public void setTranscript(String transcript){this.transcript=transcript;}
 public String getLanguage(){return language;} public void setLanguage(String language){this.language=language;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
