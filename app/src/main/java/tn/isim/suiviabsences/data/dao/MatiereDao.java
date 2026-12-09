package tn.isim.suiviabsences.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import tn.isim.suiviabsences.data.entity.Matiere;
import tn.isim.suiviabsences.data.entity.MatiereAvecNb;

@Dao
public interface MatiereDao {

    @Insert
    void inserer(Matiere m);

    @Update
    void modifier(Matiere m);

    @Delete
    void supprimer(Matiere m);

    // Requête paramétrée : une matière par son id
    @Query("SELECT * FROM matiere WHERE id = :id")
    LiveData<Matiere> getParId(int id);

    // Liste des matières + nombre d'absences non justifiées, triée par nom
    @Query("SELECT m.*, (SELECT COUNT(*) FROM absence a " +
            "WHERE a.matiereId = m.id AND a.justifiee = 0) AS nbAbsences " +
            "FROM matiere m ORDER BY m.nom ASC")
    LiveData<List<MatiereAvecNb>> getToutesParNom();

    // Même liste, triée par taux d'absence décroissant
    @Query("SELECT m.*, (SELECT COUNT(*) FROM absence a " +
            "WHERE a.matiereId = m.id AND a.justifiee = 0) AS nbAbsences " +
            "FROM matiere m " +
            "ORDER BY (CASE WHEN m.nombreSeances > 0 THEN " +
            "(SELECT COUNT(*) FROM absence a WHERE a.matiereId = m.id AND a.justifiee = 0) * 100.0 / m.nombreSeances " +
            "ELSE 0 END) DESC")
    LiveData<List<MatiereAvecNb>> getToutesParTaux();
}