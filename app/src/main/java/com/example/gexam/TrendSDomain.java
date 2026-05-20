package com.example.gexam;

public class TrendSDomain
{
    private String titulo;
    private String subtitulo;
    private String imagen;

    public TrendSDomain(String titulo, String subtitulo, String imagen ){
        this.titulo = titulo;
        this.subtitulo = subtitulo;
        this.imagen = imagen;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getSubtitulo(){
        return subtitulo;
    }

    public void setSubtitulo(String subtitulo){
        this.titulo = subtitulo;
    }

    public String getImagen(){
        return imagen;
    }

    public void setImagen(String imagen){
        this.imagen = imagen;
    }

}
