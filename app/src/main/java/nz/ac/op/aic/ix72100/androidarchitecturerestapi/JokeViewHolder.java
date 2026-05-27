package nz.ac.op.aic.ix72100.androidarchitecturerestapi;

import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;

public class JokeViewHolder extends RecyclerView.ViewHolder {
    TextView jokeId, jokeText;
    public JokeViewHolder(@NonNull View itemView) {
        super(itemView);
        jokeId = itemView.findViewById(R.id.jokeidTV);
        jokeText = itemView.findViewById(R.id.jokeTV);
    }
}
