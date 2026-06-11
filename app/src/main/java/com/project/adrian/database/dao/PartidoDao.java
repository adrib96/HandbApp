package com.project.adrian.database.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.project.adrian.entities.Partido;
import java.util.List;

@Dao
public interface PartidoDao {
    @Query("SELECT * FROM partidos ORDER BY fecha DESC")
    List<Partido> getAll();

    @Query("SELECT * FROM partidos WHERE id = :id")
    Partido getById(int id);

    @Insert
    long insert(Partido partido);

    @Update
    void update(Partido partido);

    @Delete
    void delete(Partido partido);

    @Query("DELETE FROM partidos")
    void deleteAll();
}
