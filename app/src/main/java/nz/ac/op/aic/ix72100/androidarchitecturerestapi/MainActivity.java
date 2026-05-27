package nz.ac.op.aic.ix72100.androidarchitecturerestapi;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModel;
import android.arch.lifecycle.ViewModelProviders;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.Joke;
import nz.ac.op.aic.ix72100.androidarchitecturerestapi.NetworkRestApi.ControllerJokesRestApi;

/*
https://www.goodreads.com/api/keys
key: Kwdhfp2oSGC2Ugxb2pThRQ
secret: ganyfot6KAg7kLMxxI7i5cKGANbRbexSCuNxg2NaI
 */

public class MainActivity extends AppCompatActivity {

    JokesViewModel jokesViewModel;

    RecyclerView jokesRecyclerView;
    JokesRecyclerViewAdapter jokesRecyclerViewAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // creating ViewModel object
        jokesViewModel = ViewModelProviders.of(this, new JokesViewModelFactory(this.getApplication())).get(JokesViewModel.class);

        jokesRecyclerView = findViewById(R.id.jokesRecyclerView);

        jokesRecyclerViewAdapter = new JokesRecyclerViewAdapter(new ArrayList<Joke>());

        jokesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        jokesRecyclerView.setAdapter(jokesRecyclerViewAdapter);

        jokesViewModel.getAllJokes().observe(
                MainActivity.this,
                new Observer<List<Joke>>() {
                    @Override
                    public void onChanged(@Nullable List<Joke> jokes) {
                        jokesRecyclerViewAdapter.setData(jokes);
                        Log.d("JOKE_START", "MainActivity: "+jokes.size());

                    }
                }
        );
    }

    public void getMoreJokes(View view) {
        jokesViewModel.getMoreJokes();
    }
}
