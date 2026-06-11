package com.project.adrian.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.project.adrian.database.dao.JugadorDao;
import com.project.adrian.database.dao.PartidoDao;
import com.project.adrian.database.dao.EstadisticaDao;
import com.project.adrian.entities.Jugador;
import com.project.adrian.entities.Partido;
import com.project.adrian.entities.EstadisticaJugador;

@Database(entities = {Jugador.class, Partido.class, EstadisticaJugador.class}, version = 5, exportSchema = false)
@TypeConverters({Converters.class})
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase INSTANCE;

    public abstract JugadorDao jugadorDao();
    public abstract PartidoDao partidoDao();
    public abstract EstadisticaDao estadisticaDao();

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "handbapp_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
