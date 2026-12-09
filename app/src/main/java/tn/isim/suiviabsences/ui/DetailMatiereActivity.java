package tn.isim.suiviabsences.ui;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.Locale;

import tn.isim.suiviabsences.R;
import tn.isim.suiviabsences.data.entity.Absence;
import tn.isim.suiviabsences.data.entity.Matiere;
import tn.isim.suiviabsences.databinding.ActivityDetailMatiereBinding;
import tn.isim.suiviabsences.viewmodel.AbsenceViewModel;
import tn.isim.suiviabsences.viewmodel.MatiereViewModel;

public class DetailMatiereActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "matiereId";

    private ActivityDetailMatiereBinding binding;
    private AbsenceViewModel absenceVm;
    private MatiereViewModel matiereVm;

    private Matiere matiereActuelle;

    private int matiereId;
    private int nombreSeances = 0;
    private int seuil = 25;
    private int nbAbsences = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityDetailMatiereBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        matiereId = getIntent().getIntExtra(EXTRA_ID, -1);

        matiereVm = new ViewModelProvider(this)
                .get(MatiereViewModel.class);

        absenceVm = new ViewModelProvider(this)
                .get(AbsenceViewModel.class);

        AbsenceAdapter adapter =
                new AbsenceAdapter(this::confirmerSuppressionAbsence);

        binding.recyclerAbsences.setLayoutManager(
                new LinearLayoutManager(this));

        binding.recyclerAbsences.setAdapter(adapter);

        // Récupérer les informations de la matière
        matiereVm.getMatiere(matiereId).observe(this, m -> {

            if (m == null) return;

            matiereActuelle = m;

            binding.textNom.setText(m.nom);

            nombreSeances = m.nombreSeances;
            seuil = m.seuil;

            majTaux();
        });

        // Afficher les absences
        absenceVm.getAbsences(matiereId).observe(this, liste -> {

            adapter.submitList(liste);

            binding.textVide.setVisibility(
                    liste.isEmpty() ? View.VISIBLE : View.GONE);
        });

        // Compter les absences non justifiées
        absenceVm.compterNonJustifiees(matiereId).observe(this, n -> {

            nbAbsences = n == null ? 0 : n;

            majTaux();
        });

        // Bouton Ajouter Absence
        binding.btnAjouterAbsence.setOnClickListener(
                v -> choisirType());

        // Bouton Modifier
        binding.btnModifier.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DetailMatiereActivity.this,
                    FormMatiereActivity.class
            );

            intent.putExtra(
                    FormMatiereActivity.EXTRA_ID,
                    matiereId
            );

            startActivity(intent);
        });

        // Bouton Supprimer la matière
        binding.btnSupprimer.setOnClickListener(v -> {

            if (matiereActuelle == null) return;

            new AlertDialog.Builder(this)
                    .setTitle(R.string.supprimer_matiere_titre)
                    .setMessage(R.string.supprimer_matiere_message)
                    .setPositiveButton(R.string.oui, (dialog, which) -> {

                        matiereVm.supprimer(matiereActuelle);

                        finish();
                    })
                    .setNegativeButton(R.string.annuler, null)
                    .show();
        });

        // US8 : e-mail à l'enseignant
        binding.btnMail.setOnClickListener(v -> envoyerMail());

        // US9 : partager le bilan
        binding.btnPartager.setOnClickListener(v -> partagerBilan());
    }

    private double calculerTaux() {
        return nombreSeances > 0
                ? nbAbsences * 100.0 / nombreSeances : 0;
    }

    // US6 + US7 : taux et alerte
    private void majTaux() {

        double taux = calculerTaux();

        binding.textTaux.setText(getString(
                R.string.taux_absence,
                String.format(Locale.getDefault(), "%.0f", taux)));

        boolean alerte = nombreSeances > 0 && taux >= seuil;

        binding.textTaux.setTextColor(
                getColor(alerte ? R.color.alerte : R.color.ok));

        binding.textAlerte.setVisibility(
                alerte ? View.VISIBLE : View.GONE);
    }

    // Ajouter une absence
    private void choisirType() {

        String[] types = {"Cours", "TP", "TD"};

        new AlertDialog.Builder(this)
                .setTitle(R.string.type_seance)
                .setItems(types, (d, which) -> {

                    Absence a = new Absence();

                    a.matiereId = matiereId;
                    a.date = System.currentTimeMillis();
                    a.typeSeance = types[which];
                    a.justifiee = false;
                    a.remarque = "";

                    absenceVm.inserer(a);
                })
                .show();
    }

    // Supprimer une absence
    private void confirmerSuppressionAbsence(Absence a) {

        new AlertDialog.Builder(this)
                .setMessage(R.string.supprimer_absence_message)
                .setPositiveButton(R.string.supprimer,
                        (d, w) -> absenceVm.supprimer(a))
                .setNegativeButton(R.string.annuler, null)
                .show();
    }

    // US8 : envoyer un e-mail à l'enseignant
    private void envoyerMail() {

        if (matiereActuelle == null) return;

        String email = matiereActuelle.emailEnseignant;

        if (email == null || email.trim().isEmpty()) {
            Toast.makeText(this, R.string.email_manquant,
                    Toast.LENGTH_LONG).show();
            return;
        }

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_EMAIL,
                new String[]{email.trim()});
        intent.putExtra(Intent.EXTRA_SUBJECT,
                getString(R.string.objet_mail, matiereActuelle.nom));

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.aucune_app,
                    Toast.LENGTH_LONG).show();
        }
    }

    // US9 : partager le bilan
    private void partagerBilan() {

        if (matiereActuelle == null) return;

        String bilan = getString(R.string.bilan_partage,
                matiereActuelle.nom,
                nbAbsences,
                nombreSeances,
                String.format(Locale.getDefault(), "%.0f",
                        calculerTaux()));

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, bilan);

        try {
            startActivity(Intent.createChooser(intent,
                    getString(R.string.partager)));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.aucune_app,
                    Toast.LENGTH_LONG).show();
        }
    }
}