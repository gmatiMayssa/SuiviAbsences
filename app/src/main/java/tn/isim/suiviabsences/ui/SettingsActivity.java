package tn.isim.suiviabsences.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import tn.isim.suiviabsences.R;
import tn.isim.suiviabsences.databinding.ActivitySettingsBinding;
import tn.isim.suiviabsences.util.Prefs;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivitySettingsBinding binding =
                ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Thème sombre
        binding.switchSombre.setChecked(Prefs.estSombre(this));
        binding.switchSombre.setOnCheckedChangeListener((b, sombre) -> {
            Prefs.setSombre(this, sombre);
            Prefs.appliquerTheme(this);
        });

        // Tri des matières
        binding.radioTri.check(
                Prefs.getTri(this) == Prefs.TRI_TAUX
                        ? R.id.radioTaux : R.id.radioNom);

        binding.radioTri.setOnCheckedChangeListener((g, id) ->
                Prefs.setTri(this,
                        id == R.id.radioTaux
                                ? Prefs.TRI_TAUX : Prefs.TRI_NOM));

        // Langue FR / EN
        binding.btnLangue.setOnClickListener(v -> {
            boolean anglais = getResources().getConfiguration()
                    .getLocales().get(0).getLanguage().equals("en");
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags(anglais ? "fr" : "en"));
        });
    }
}