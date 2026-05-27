package nz.ac.op.aic.ix72100.androidarchitecturerestapi;

import android.arch.lifecycle.LiveData;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import java.util.List;

import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.Joke;

public class JokesRecyclerViewAdapter extends RecyclerView.Adapter<JokeViewHolder> {

    List<Joke> allJokes;


    public JokesRecyclerViewAdapter(List<Joke> allJokes){
        this.allJokes = allJokes;
    }

    @NonNull
    @Override
    public JokeViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new JokeViewHolder(
                        LayoutInflater.from(viewGroup.getContext())
                                .inflate(
                                        R.layout.joke_layout,
                                        viewGroup,
                                        false
                                )
                );
    }

    @Override
    public void onBindViewHolder(@NonNull JokeViewHolder jokeViewHolder, int i) {
        Joke joke = allJokes.get(i);
        jokeViewHolder.jokeId.setText("" + joke.getId());
        jokeViewHolder.jokeText.setText(joke.getJoke());
    }

    @Override
    public int getItemCount() {
        return allJokes.size();
    }

    public void setData(List<Joke> jokes){
        this.allJokes = jokes;
        notifyDataSetChanged();
    }
}
