package tn.isim.suiviabsences.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.List;

import tn.isim.suiviabsences.data.entity.MatiereAvecNb;
import tn.isim.suiviabsences.databinding.ActivityMainBinding;
import tn.isim.suiviabsences.util.Prefs;
import tn.isim.suiviabsences.viewmodel.MatiereViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MatiereViewModel vm;
    private MatiereAdapter adapter;

    private LiveData<List<MatiereAvecNb>> source;
    private Observer<List<MatiereAvecNb>> observer;
    private int triApplique = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new MatiereAdapter(item -> {
            Intent intent = new Intent(this, DetailMatiereActivity.class);
            intent.putExtra(DetailMatiereActivity.EXTRA_ID, item.matiere.id);
            startActivity(intent);
        });
        binding.recyclerMatieres.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerMatieres.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(MatiereViewModel.class);

        observer = liste -> {
            adapter.submitList(liste);
            binding.textVide.setVisibility(
                    liste.isEmpty() ? View.VISIBLE : View.GONE);
        };

        // Le bouton + ouvre le formulaire d'ajout
        binding.fabAjouter.setOnClickListener(v ->
                startActivity(new Intent(this, FormMatiereActivity.class)));

        // Le bouton Réglages ouvre l'écran des réglages
        binding.btnReglages.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();

        // US10 : appliquer le tri choisi dans les réglages
        int tri = Prefs.getTri(this);
        if (tri == triApplique) return;

        if (source != null) {
            source.removeObserver(observer);
        }

        source = (tri == Prefs.TRI_TAUX)
                ? vm.getMatieresParTaux()
                : vm.getMatieresParNom();

        source.observe(this, observer);
        triApplique = tri;
    }
}
