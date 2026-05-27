package nz.ac.op.aic.ix72100.androidarchitecturerestapi.NetworkRestApi;

import android.os.AsyncTask;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.List;

import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.Joke;
import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.JokeDao;
import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.Jokes;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ControllerJokesRestApi
        implements retrofit2.Callback<Jokes> {

    final String BASE_URL = "http://api.icndb.com/jokes/";

    JokeDao jokeDao;

    public ControllerJokesRestApi(JokeDao jokeDao){
        this.jokeDao = jokeDao;
    }


    public void start(){
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        JokesRestApi jokesRestApi =
                retrofit.create(JokesRestApi.class);
        Call<Jokes> call = jokesRestApi.getJokes(10);
        call.enqueue(this);
    }

    @Override
    public void onResponse(Call<Jokes> call, Response<Jokes> response) {
        if(response.isSuccessful()){
            Jokes jokes = response.body();
            for(int i = 0; i < jokes.getValue().size(); i++){
                Log.d("JOKE_INFO", "Joke ID: " + i);
                Log.d("JOKE_INFO", "Joke: " + jokes.getValue().get(i).getJoke());
            }
            // inserting into Database
            insertJokes(jokes.getValue());
        } else {
            Log.d("RES_ERR", response.errorBody().toString());
        }
    }

    public void insertJokes(List<Joke> jokes){
        new InsertJokesAsyncTask(jokeDao).execute(jokes);
    }

    @Override
    public void onFailure(Call<Jokes> call, Throwable t) {
        t.printStackTrace();
    }

    private static class InsertJokesAsyncTask extends
            AsyncTask<List<Joke>, Void, Void> {

        private JokeDao jokeDao;

        public InsertJokesAsyncTask(JokeDao jokeDao){
            this.jokeDao = jokeDao;
        }

        @Override
        protected Void doInBackground(List<Joke>... lists) {
            jokeDao.insertJokes(lists[0]);
            return null;
        }
    }
}
