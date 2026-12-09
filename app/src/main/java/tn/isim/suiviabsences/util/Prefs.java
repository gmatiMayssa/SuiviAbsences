package tn.isim.suiviabsences.util;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

public class Prefs {

    private static final String NOM = "reglages";
    private static final String CLE_SOMBRE = "theme_sombre";
    private static final String CLE_TRI = "tri";

    public static final int TRI_NOM = 0;
    public static final int TRI_TAUX = 1;

    private static SharedPreferences sp(Context c) {
        return c.getSharedPreferences(NOM, Context.MODE_PRIVATE);
    }

    public static boolean estSombre(Context c) {
        return sp(c).getBoolean(CLE_SOMBRE, false);
    }

    public static void setSombre(Context c, boolean sombre) {
        sp(c).edit().putBoolean(CLE_SOMBRE, sombre).apply();
    }

    public static int getTri(Context c) {
        return sp(c).getInt(CLE_TRI, TRI_NOM);
    }

    public static void setTri(Context c, int tri) {
        sp(c).edit().putInt(CLE_TRI, tri).apply();
    }

    public static void appliquerTheme(Context c) {
        AppCompatDelegate.setDefaultNightMode(
                estSombre(c)
                        ? AppCompatDelegate.MODE_NIGHT_YES
                        : AppCompatDelegate.MODE_NIGHT_NO);
    }
}