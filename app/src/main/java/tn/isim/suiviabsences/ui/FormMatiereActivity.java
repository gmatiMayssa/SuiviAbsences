
package tn.isim.suiviabsences.ui;

import android.os.Bundle;
import android.util.Patterns;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import tn.isim.suiviabsences.R;
import tn.isim.suiviabsences.data.entity.Matiere;
import tn.isim.suiviabsences.databinding.ActivityFormMatiereBinding;
import tn.isim.suiviabsences.viewmodel.MatiereViewModel;

public class FormMatiereActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "matiereId";

    private ActivityFormMatiereBinding binding;
    private MatiereViewModel vm;
    private int matiereId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityFormMatiereBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        vm = new ViewModelProvider(this).get(MatiereViewModel.class);

        // Vérifier si on est en mode modification
        matiereId = getIntent().getIntExtra(EXTRA_ID, -1);

        if (matiereId != -1) {
            binding.textTitre.setText(R.string.modifier_matiere);
        } else {
            binding.textTitre.setText(R.string.ajouter_matiere);
        }

        if (matiereId != -1) {
            setTitle("Modifier une matière");

            vm.getMatiere(matiereId).observe(this, m -> {
                if (m != null) {
                    binding.editNom.setText(m.nom);
                    binding.editSeances.setText(String.valueOf(m.nombreSeances));
                    binding.editSeuil.setText(String.valueOf(m.seuil));
                    binding.editEmail.setText(m.emailEnseignant);
                }
            });
        } else {
            setTitle("Ajouter une matière");
        }

        binding.btnEnregistrer.setOnClickListener(v -> enregistrer());
        binding.btnAnnuler.setOnClickListener(v -> finish());
    }

    private void enregistrer() {

        String nom = binding.editNom.getText().toString().trim();
        String sSeances = binding.editSeances.getText().toString().trim();
        String sSeuil = binding.editSeuil.getText().toString().trim();
        String email = binding.editEmail.getText().toString().trim();

        binding.layoutNom.setError(null);
        binding.layoutSeances.setError(null);
        binding.layoutSeuil.setError(null);
        binding.layoutEmail.setError(null);

        boolean ok = true;

        if (nom.isEmpty()) {
            binding.layoutNom.setError(getString(R.string.erreur_nom));
            ok = false;
        }

        int seances = 0;
        try {
            seances = Integer.parseInt(sSeances);
        } catch (NumberFormatException ignored) {
        }

        if (seances <= 0) {
            binding.layoutSeances.setError(getString(R.string.erreur_seances));
            ok = false;
        }

        int seuil = 0;
        try {
            seuil = Integer.parseInt(sSeuil);
        } catch (NumberFormatException ignored) {
        }

        if (seuil < 1 || seuil > 100) {
            binding.layoutSeuil.setError(getString(R.string.erreur_seuil));
            ok = false;
        }

        if (!email.isEmpty() &&
                !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.layoutEmail.setError(getString(R.string.erreur_email));
            ok = false;
        }

        if (!ok) return;

        Matiere m = new Matiere();

        m.nom = nom;
        m.nombreSeances = seances;
        m.seuil = seuil;
        m.emailEnseignant = email;

        if (matiereId != -1) {
            // Modification de la matière existante
            m.id = matiereId;
            vm.modifier(m);
        } else {
            // Ajout d'une nouvelle matière
            vm.inserer(m);
        }

        finish();
    }
}
