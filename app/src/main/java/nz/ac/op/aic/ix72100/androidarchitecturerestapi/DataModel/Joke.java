package nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel;

import android.arch.persistence.room.ColumnInfo;
import android.arch.persistence.room.Entity;
import android.arch.persistence.room.PrimaryKey;

import java.util.List;

@Entity(tableName = "Jokes")
public class Joke {
    @PrimaryKey
    @ColumnInfo(name = "Joke_ID")
    private int id;
    @ColumnInfo(name = "Joke")
    private String joke;

    public Joke(int id, String joke) {
        this.id = id;
        this.joke = joke;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setJoke(String joke) {
        this.joke = joke;
    }

    public int getId() {

        return id;
    }

    public String getJoke() {
        return joke;
    }
}
