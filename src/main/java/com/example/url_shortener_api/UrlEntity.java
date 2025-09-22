/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.url_shortener_api;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="url_mappings")
public class UrlEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String originalUrl;
    
    @Column(unique = true, nullable = false)
    private String shortCode;
    
    private LocalDateTime createdAt;
    
    public UrlEntity(){
        this.createdAt = LocalDateTime.now();
    }
    public UrlEntity(String originalUrl, String shortCode){
        this();
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getOriginalUrl(){
        return originalUrl;
    }
    public void setOriginalUrl(String originalUrl){
        this.originalUrl = originalUrl;
    }
    public String getShortCode(){
        return shortCode;
    }
    public void setShortCode(String shortCode){
        this.shortCode = shortCode;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }
    
}
