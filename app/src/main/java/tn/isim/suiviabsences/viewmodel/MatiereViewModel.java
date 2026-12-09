package tn.isim.suiviabsences.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import tn.isim.suiviabsences.data.database.Repository;
import tn.isim.suiviabsences.data.entity.Matiere;
import tn.isim.suiviabsences.data.entity.MatiereAvecNb;

/** ViewModel des matières : survit à la rotation de l'écran. */
public class MatiereViewModel extends AndroidViewModel {

    private final Repository repository;

    public MatiereViewModel(@NonNull Application app) {
        super(app);
        repository = new Repository(app);
    }

    public LiveData<List<MatiereAvecNb>> getMatieresParNom()  { return repository.getMatieresParNom(); }
    public LiveData<List<MatiereAvecNb>> getMatieresParTaux() { return repository.getMatieresParTaux(); }
    public LiveData<Matiere> getMatiere(int id)               { return repository.getMatiere(id); }

    public void inserer(Matiere m)   { repository.inserer(m); }
    public void modifier(Matiere m)  { repository.modifier(m); }
    public void supprimer(Matiere m) { repository.supprimer(m); }
}