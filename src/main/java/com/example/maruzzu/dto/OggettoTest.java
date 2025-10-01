package com.example.maruzzu.dto;

public class OggettoTest {

    private String id;
    private int numero;

    public OggettoTest(String in) {

        this.id = in;
        this.numero = 0;

    }

    public  OggettoTest(String in, int n){
        this.id = in;
        this.numero = n;

    }
    public OggettoTest() {

        this.id = "Default";
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
}
