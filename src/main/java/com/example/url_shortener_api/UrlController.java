/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.url_shortener_api;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
@RestController
@RequestMapping("/api/v1")
public class UrlController {
    @Autowired
    private UrlService urlService;
    @PostMapping("/shorten")
    public String shortenUrl(@RequestBody String originalUrl){
        return urlService.shortenUrl(originalUrl);
    }
    @GetMapping("/{shortCode}")
    public void redirectToOriginalUrl(@PathVariable String shortCode, HttpServletResponse response)throws IOException{
        String originalUrl = urlService.getOriginalUrl(shortCode);
        if(originalUrl != null){
            response.sendRedirect(originalUrl);
        }else{
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Short code not found");
        }
    }
    
    
}
