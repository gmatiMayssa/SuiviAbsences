package tn.isim.suiviabsences.data.database;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import tn.isim.suiviabsences.data.dao.AbsenceDao;
import tn.isim.suiviabsences.data.dao.MatiereDao;
import tn.isim.suiviabsences.data.entity.Absence;
import tn.isim.suiviabsences.data.entity.Matiere;
import tn.isim.suiviabsences.data.entity.MatiereAvecNb;

/** Intermédiaire entre les ViewModel et les DAO. */
public class Repository {

    private final MatiereDao matiereDao;
    private final AbsenceDao absenceDao;

    // Les écritures se font sur un thread secondaire, jamais sur le thread principal
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public Repository(Application app) {
        AppDatabase db = AppDatabase.getInstance(app);
        matiereDao = db.matiereDao();
        absenceDao = db.absenceDao();
    }

    // ----- Matières -----
    public LiveData<List<MatiereAvecNb>> getMatieresParNom()  { return matiereDao.getToutesParNom(); }
    public LiveData<List<MatiereAvecNb>> getMatieresParTaux() { return matiereDao.getToutesParTaux(); }
    public LiveData<Matiere> getMatiere(int id)               { return matiereDao.getParId(id); }

    public void inserer(Matiere m)   { executor.execute(() -> matiereDao.inserer(m)); }
    public void modifier(Matiere m)  { executor.execute(() -> matiereDao.modifier(m)); }
    public void supprimer(Matiere m) { executor.execute(() -> matiereDao.supprimer(m)); }

    // ----- Absences -----
    public LiveData<List<Absence>> getAbsences(int matiereId)    { return absenceDao.getParMatiere(matiereId); }
    public LiveData<Integer> compterNonJustifiees(int matiereId) { return absenceDao.compterNonJustifiees(matiereId); }

    public void insererAbsence(Absence a)   { executor.execute(() -> absenceDao.inserer(a)); }
    public void supprimerAbsence(Absence a) { executor.execute(() -> absenceDao.supprimer(a)); }
}