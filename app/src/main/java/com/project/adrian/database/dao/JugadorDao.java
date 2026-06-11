package com.project.adrian.database.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.project.adrian.entities.Jugador;
import java.util.List;

@Dao
public interface JugadorDao {
    @Query("SELECT * FROM jugadores")
    List<Jugador> getAll();

    @Query("SELECT * FROM jugadores WHERE dorsal = :dorsal")
    Jugador getByDorsal(String dorsal);

    @Query("SELECT * FROM jugadores WHERE dorsal IN (SELECT jugadorDorsal FROM estadisticas_jugadores WHERE partidoId = :partidoId)")
    List<Jugador> getJugadoresByPartido(int partidoId);

    @Insert
    void insert(Jugador jugador);

    @Update
    void update(Jugador jugador);

    @Delete
    void delete(Jugador jugador);

    @Query("DELETE FROM jugadores")
    void deleteAll();
}
