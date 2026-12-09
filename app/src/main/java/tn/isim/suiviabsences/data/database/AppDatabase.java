package tn.isim.suiviabsences.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import tn.isim.suiviabsences.data.dao.AbsenceDao;
import tn.isim.suiviabsences.data.dao.MatiereDao;
import tn.isim.suiviabsences.data.entity.Absence;
import tn.isim.suiviabsences.data.entity.Matiere;

/** Base de données Room : point d'entrée unique vers les DAO. */
@Database(entities = {Matiere.class, Absence.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract MatiereDao matiereDao();
    public abstract AbsenceDao absenceDao();

    private static volatile AppDatabase instance;   // une seule instance (singleton)

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "absences.db").build();
                }
            }
        }
        return instance;
    }
}