package com.franmauriz.interceptor.app_horario.controllers;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/app")
public class AppController {

    @GetMapping("/inter") 
    public ResponseEntity<?> inter(HttpServletRequest request){
        Map<String,Object> data = new HashMap<>();
        data.put("title","Bienvenidos al sistema de atención al cliente");
        data.put("time",new Date());
        data.put("message", request.getAttribute("message"));
        
        return ResponseEntity.ok(data);
    }

}
