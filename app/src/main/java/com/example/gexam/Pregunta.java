package com.example.gexam;

public class Pregunta {

    private final String enunciado;
    private final String[] opciones;
    private final int indiceCorrecto;

    public Pregunta(String enunciado, String[] opciones, int indiceCorrecto) {
        this.enunciado = enunciado;
        this.opciones = opciones;
        this.indiceCorrecto = indiceCorrecto;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String[] getOpciones() {
        return opciones;
    }

    public int getIndiceCorrecto() {
        return indiceCorrecto;
    }
}
