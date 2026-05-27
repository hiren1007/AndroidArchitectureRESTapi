package nz.ac.op.aic.ix72100.androidarchitecturerestapi.NetworkRestApi;

import java.util.List;

import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.Joke;
import nz.ac.op.aic.ix72100.androidarchitecturerestapi.DataModel.Jokes;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface JokesRestApi {
    @GET("random/{num}")
    Call<Jokes> getJokes(@Path("num") int num);
}
