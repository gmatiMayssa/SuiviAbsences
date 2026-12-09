package tn.isim.suiviabsences.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import tn.isim.suiviabsences.databinding.ActivityMainBinding;
import tn.isim.suiviabsences.viewmodel.MatiereViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        MatiereAdapter adapter = new MatiereAdapter(item -> {
            Intent intent = new Intent(this, DetailMatiereActivity.class);
            intent.putExtra(DetailMatiereActivity.EXTRA_ID, item.matiere.id);
            startActivity(intent);
        });
        binding.recyclerMatieres.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerMatieres.setAdapter(adapter);

        MatiereViewModel vm = new ViewModelProvider(this).get(MatiereViewModel.class);
        vm.getMatieresParNom().observe(this, liste -> {
            adapter.submitList(liste);
            binding.textVide.setVisibility(liste.isEmpty() ? View.VISIBLE : View.GONE);
        });

        // Le bouton + ouvre le formulaire d'ajout
        binding.fabAjouter.setOnClickListener(v ->
                startActivity(new Intent(this, FormMatiereActivity.class)));
    }
}