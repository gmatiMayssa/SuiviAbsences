package tn.isim.suiviabsences.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

import tn.isim.suiviabsences.data.entity.Absence;

@Dao
public interface AbsenceDao {

    @Insert
    void inserer(Absence a);

    @Delete
    void supprimer(Absence a);

    // Requête paramétrée : absences d'une matière, la plus récente d'abord
    @Query("SELECT * FROM absence WHERE matiereId = :matiereId ORDER BY date DESC")
    LiveData<List<Absence>> getParMatiere(int matiereId);

    // Nombre d'absences non justifiées (sert au calcul du taux)
    @Query("SELECT COUNT(*) FROM absence WHERE matiereId = :matiereId AND justifiee = 0")
    LiveData<Integer> compterNonJustifiees(int matiereId);
}