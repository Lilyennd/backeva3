package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "encuestas")
public class Encuesta {

    // Lo crea la app: "E1-beneficiario@syncpass.cl". Así un reintento no duplica la encuesta
    @Id
    private String id;

    private Long eventoId;
    private String correoUsuario;

    private int instructor;
    private int ayudas;
    private int voluntarios;

    private String recomendaria;

    @Column(length = 1000)
    private String comentario;

    // Se le pone otro nombre a la columna para evitar problemas con palabras reservadas de H2
    @Column(name = "marca_tiempo")
    private long timestamp;

    public Encuesta() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Long getEventoId() { return eventoId; }
    public void setEventoId(Long eventoId) { this.eventoId = eventoId; }
    public String getCorreoUsuario() { return correoUsuario; }
    public void setCorreoUsuario(String correoUsuario) { this.correoUsuario = correoUsuario; }
    public int getInstructor() { return instructor; }
    public void setInstructor(int instructor) { this.instructor = instructor; }
    public int getAyudas() { return ayudas; }
    public void setAyudas(int ayudas) { this.ayudas = ayudas; }
    public int getVoluntarios() { return voluntarios; }
    public void setVoluntarios(int voluntarios) { this.voluntarios = voluntarios; }
    public String getRecomendaria() { return recomendaria; }
    public void setRecomendaria(String recomendaria) { this.recomendaria = recomendaria; }
    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}