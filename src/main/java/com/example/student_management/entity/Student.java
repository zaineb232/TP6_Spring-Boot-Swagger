package com.example.student_management.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "students")
@Schema(description = "Entité représentant un étudiant")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant unique de l'étudiant", example = "1")
    private int id;
    
    @Column(name = "nom", nullable = false)
    @Schema(description = "Nom de famille de l'étudiant", example = "Dupont", required = true)
    private String nom;
    
    @Column(name = "prenom", nullable = false)
    @Schema(description = "Prénom de l'étudiant", example = "Jean", required = true)
    private String prenom;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_naissance")
    @Schema(description = "Date de naissance de l'étudiant", example = "2000-05-15")
    private Date dateNaissance;

    // Constructeurs
    public Student() {
    }

    public Student(String nom, String prenom, Date dateNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", dateNaissance=" + dateNaissance +
                '}';
    }
}
