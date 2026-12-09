package tn.isim.suiviabsences.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/** Entité parent : une matière. */
@Entity(tableName = "matiere")
public class Matiere {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String nom;
    public int nombreSeances;
    public int seuil;              // en pourcentage, 25 par défaut
    public String emailEnseignant;
}