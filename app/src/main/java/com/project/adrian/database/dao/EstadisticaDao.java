package com.project.adrian.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.project.adrian.entities.EstadisticaJugador;
import java.util.List;

@Dao
public interface EstadisticaDao {
    @Query("SELECT * FROM estadisticas_jugadores WHERE partidoId = :partidoId")
    List<EstadisticaJugador> getStatsByPartido(int partidoId);

    @Query("SELECT * FROM estadisticas_jugadores WHERE partidoId = :partidoId AND jugadorDorsal = :dorsal")
    EstadisticaJugador getStatsByJugador(int partidoId, String dorsal);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(EstadisticaJugador stats);

    @Update
    void update(EstadisticaJugador stats);

    @Query("DELETE FROM estadisticas_jugadores WHERE partidoId = :partidoId")
    void deleteByPartido(int partidoId);
}
