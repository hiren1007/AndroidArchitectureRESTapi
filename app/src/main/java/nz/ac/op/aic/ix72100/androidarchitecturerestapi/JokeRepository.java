package nz.ac.op.aic.ix72100.androidarchitecturerestapi;

import android.app.Application;
import android.arch.lifecycle.LiveData;
import android.os.AsyncTask;

import java.util.List;

import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.Joke;
import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.JokeDao;
import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.JokeDatabase;
import nz.ac.op.aic.ix72100.androidarchitecturerestapi.NetworkRestApi.ControllerJokesRestApi;

public class JokeRepository {

    private JokeDao jokeDao;
    private LiveData<List<Joke>> allJokes;
    private ControllerJokesRestApi restApi;

    public JokeRepository(Application application){
        // Creating DB
        JokeDatabase jokeDatabase = JokeDatabase.getDBInstance(application);
        jokeDao = jokeDatabase.jokeDao();
        allJokes = jokeDao.getAllJokes();
        // Creating REST API Controller
        restApi = new ControllerJokesRestApi(jokeDao);
        restApi.start();
    }

    public void getMoreJokes(){
        restApi.start();
    }

    public LiveData<List<Joke>> getAllJokes(){
        return allJokes;
    }
}
