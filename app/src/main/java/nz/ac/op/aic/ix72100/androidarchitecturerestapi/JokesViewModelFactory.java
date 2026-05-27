package nz.ac.op.aic.ix72100.androidarchitecturerestapi;

import android.app.Application;
import android.arch.lifecycle.ViewModel;
import android.arch.lifecycle.ViewModelProvider;
import android.support.annotation.NonNull;

public class JokesViewModelFactory extends ViewModelProvider.NewInstanceFactory {
    private Application application;

    public JokesViewModelFactory(Application application){
        this.application = application;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        return (T) new JokesViewModel(application);
    }
}
