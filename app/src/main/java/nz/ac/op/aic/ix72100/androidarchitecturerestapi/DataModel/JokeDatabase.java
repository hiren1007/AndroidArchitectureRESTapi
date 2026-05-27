package nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel;

import android.arch.persistence.db.SupportSQLiteDatabase;
import android.arch.persistence.room.Database;
import android.arch.persistence.room.Entity;
import android.arch.persistence.room.Room;
import android.arch.persistence.room.RoomDatabase;
import android.content.Context;
import android.os.AsyncTask;
import android.support.annotation.NonNull;

@Database(
        entities = Joke.class,
        version = 1,
        exportSchema = false
)
public abstract class JokeDatabase extends RoomDatabase {
    private static JokeDatabase jokeDatabase = null;

    public abstract JokeDao jokeDao();

    public static synchronized JokeDatabase getDBInstance(Context context){
        if(jokeDatabase == null){
            jokeDatabase = Room.databaseBuilder(
                    context.getApplicationContext(),
                    JokeDatabase.class,
                    "Joke Rest Database"
            )
                    .fallbackToDestructiveMigration()
                    .addCallback(roomCallBack)
                    .build();
        }
        return jokeDatabase;
    }

    private static RoomDatabase.Callback roomCallBack =
            new RoomDatabase.Callback(){
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
        }



    };

    private static class PopulateDBAsyncTask extends AsyncTask<Void, Void, Void>{
        private JokeDao jokeDao;

        public PopulateDBAsyncTask(JokeDatabase db){
            this.jokeDao = db.jokeDao();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            jokeDao.insertJoke(new Joke(1, "our initial joke 1"));
            jokeDao.insertJoke(new Joke(2, "our initial joke 2"));
            jokeDao.insertJoke(new Joke(3, "our initial joke 3"));
            jokeDao.insertJoke(new Joke(10, "our initial joke 10"));
            return null;
        }
    }
}
