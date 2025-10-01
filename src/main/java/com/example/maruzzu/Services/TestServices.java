package com.example.maruzzu.Services;

import com.example.maruzzu.dto.OggettoTest;
import org.springframework.stereotype.Service;

@Service
public class TestServices {

    public OggettoTest rework(OggettoTest old ){
        OggettoTest nuovo = new OggettoTest();
        nuovo.setId(old.getId());
        old.setId("");
        nuovo.setNumero(old.getNumero()+1);

        return nuovo;
    }








}
