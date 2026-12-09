package tn.isim.suiviabsences.data.entity;

import androidx.room.Embedded;

/** Résultat de requête : une matière + son nombre d'absences non justifiées. */
public class MatiereAvecNb {
    @Embedded
    public Matiere matiere;
    public int nbAbsences;
}