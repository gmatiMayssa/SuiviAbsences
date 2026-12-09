package tn.isim.suiviabsences.data.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** Entité enfant : une absence liée à une matière. */
@Entity(tableName = "absence",
        foreignKeys = @ForeignKey(
                entity = Matiere.class,
                parentColumns = "id",
                childColumns = "matiereId",
                onDelete = ForeignKey.CASCADE),   // supprimer la matière supprime ses absences
        indices = @Index("matiereId"))
public class Absence {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int matiereId;          // clé étrangère vers Matiere.id
    public long date;              // timestamp en millisecondes
    public String typeSeance;      // "Cours", "TP" ou "TD"
    public boolean justifiee;
    public String remarque;
}