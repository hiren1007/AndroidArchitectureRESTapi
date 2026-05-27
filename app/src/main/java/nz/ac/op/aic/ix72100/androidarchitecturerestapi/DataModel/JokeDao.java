package nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel;

import android.arch.lifecycle.LiveData;
import android.arch.persistence.room.Dao;
import android.arch.persistence.room.Delete;
import android.arch.persistence.room.Insert;
import android.arch.persistence.room.OnConflictStrategy;
import android.arch.persistence.room.Query;
import android.arch.persistence.room.Update;

import java.util.List;

@Dao
public interface JokeDao {

    @Query("SELECT * FROM Jokes")
    LiveData<List<Joke>> getAllJokes();


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertJoke(Joke joke);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertJokes(List<Joke> jokes);

    @Delete
    void deleteJoke(Joke joke);

    @Update
    void updateJoke(Joke joke);

    @Query("Delete from Jokes")
    void deleteAll();
}
