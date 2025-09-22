/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.url_shortener_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.Random;
@Service
public class UrlService {
    @Autowired
    private UrlRepository urlRepository;
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int CODE_LENGTH = 7;
    private final Random random = new Random();
    public String shortenUrl(String originalUrl){
        String shortCode = generateShortCode();
        UrlEntity newEntry = new UrlEntity(originalUrl, shortCode);
        urlRepository.save(newEntry);
        return shortCode;
        
    }
    public String getOriginalUrl(String shortCode){
        UrlEntity entity = urlRepository.findByShortCode(shortCode);
        if(entity != null){
            return entity.getOriginalUrl();
        }else{
            return null;
        }
    }
    private String generateShortCode(){
        StringBuilder code = new StringBuilder();
        for(int i=0;i< CODE_LENGTH; i++){
            int index = random.nextInt(CHARACTERS.length());
            code.append(CHARACTERS.charAt(index));
        }
        return code.toString(); 
    }
}
