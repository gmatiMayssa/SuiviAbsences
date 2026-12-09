package tn.isim.suiviabsences.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import tn.isim.suiviabsences.data.database.Repository;
import tn.isim.suiviabsences.data.entity.Absence;

/** ViewModel des absences d'une matière. */
public class AbsenceViewModel extends AndroidViewModel {

    private final Repository repository;

    public AbsenceViewModel(@NonNull Application app) {
        super(app);
        repository = new Repository(app);
    }

    public LiveData<List<Absence>> getAbsences(int matiereId)    { return repository.getAbsences(matiereId); }
    public LiveData<Integer> compterNonJustifiees(int matiereId) { return repository.compterNonJustifiees(matiereId); }

    public void inserer(Absence a)   { repository.insererAbsence(a); }
    public void supprimer(Absence a) { repository.supprimerAbsence(a); }
}