package com.example.DirectusFormExtend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
public class FormDataResponseDto {
    private int id;

    // Directus system fields
    private String status;
    private String sort;

    @JsonProperty("user_created")
    private String userCreated;

    @JsonProperty("date_created")
    private String dateCreated; // Or Date object if you want to parse it

    // Form fields from your schema
    @JsonProperty("Nom")
    private String Nom;

    @JsonProperty("Prenom")
    private String Prenom;

    @JsonProperty("Ville_de_residence")
    private String villeDeResidence;

    @JsonProperty("Age")
    private Integer Age;

    @JsonProperty("Tel")
    private String tel; // Changed to String to handle formatting

    @JsonProperty("Email")
    private String Email;

    @JsonProperty("Dernier_diplome")
    private String dernierDiplome;

    @JsonProperty("Situation_matrimoniale")
    private String situationMatrimoniale;

    @JsonProperty("Nombre_d_enfants")
    private String nombreDEntants; // Kept as String as per your schema

    @JsonProperty("a_deja_travaille")
    private String aDejaTravaille;

    @JsonProperty("dernier_emploi")
    private String dernierEmploi;

    @JsonProperty("Nouvel_emploi_jours_et_horaires")
    private List<String> nouvelEmploiJoursEtHoraires; // JSON array in schema

    @JsonProperty("Travail_hors_de_la_ville")
    private String travailHorsDeLaVille;

    @JsonProperty("Condition_de_travail")
    private String conditionDeTravail;

    @JsonProperty("Salaire_minimum")
    private String salaireMinimum; // Kept as String as per your schema

    @JsonProperty("Salaire_souhaite")
    private String salaireSouhaite; // Kept as String as per your schema

    @JsonProperty("Methodes_de_remuneration")
    private String methodesDeRemuneration;

    @JsonProperty("Villes_de_preference")
    private List<String> villesDePreference; // JSON array in schema
}

