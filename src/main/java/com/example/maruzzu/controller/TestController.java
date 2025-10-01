package com.example.maruzzu.controller;

import com.example.maruzzu.Services.TestServices;
import com.example.maruzzu.dto.Creazione;
import com.example.maruzzu.dto.OggettoTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;


@RestController
public class TestController {
    RestTemplate client = new RestTemplate();

    private final TestServices testServices;


    @Autowired
    public TestController(TestServices testServices){
        this.testServices = testServices;
    }
   @GetMapping ("/test")
    public String primo() {
        return "Ciao" ;

    }
    @PostMapping("/test")
    public Creazione secondo(@RequestBody Creazione x){
        client.postForObject("http://localhost:8081/prova", x, Creazione.class);
        Creazione prova = new Creazione(x.getValore());
       return prova ;


    }

    @PutMapping("/test")
    public OggettoTest terzo (@RequestBody OggettoTest x){
        client.put("http://localhost:8081/prova", x, Creazione.class);
        x = testServices.rework(x);

        return x;
    }



}
