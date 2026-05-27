package nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Jokes {
    private List<Joke> value;

    public void setValue(List<Joke> value) {
        this.value = value;
    }

    public List<Joke> getValue() {
        return value;
    }
}
