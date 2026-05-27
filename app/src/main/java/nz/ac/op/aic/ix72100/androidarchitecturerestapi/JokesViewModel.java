package nz.ac.op.aic.ix72100.androidarchitecturerestapi;

import android.app.Application;
import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.ViewModel;

import java.util.List;

import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.Joke;

public class JokesViewModel extends ViewModel {
    private LiveData<List<Joke>> allJokes;
    private JokeRepository jokeRepository;

    public JokesViewModel(Application application){
        jokeRepository = new JokeRepository(application);
        allJokes = jokeRepository.getAllJokes();
    }

    public LiveData<List<Joke>> getAllJokes() {
        return allJokes;
    }

    public void getMoreJokes(){
        jokeRepository.getMoreJokes();
    }
}
