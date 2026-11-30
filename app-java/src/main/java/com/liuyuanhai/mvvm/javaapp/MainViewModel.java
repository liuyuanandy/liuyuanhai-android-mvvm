package com.liuyuanhai.mvvm.javaapp;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MainViewModel extends ViewModel {
    private final UserRepository repository = new UserRepository();
    private final MutableLiveData<User> user = new MutableLiveData<>();
    private final MutableLiveData<Exception> error = new MutableLiveData<>();

    public LiveData<User> getUser() {
        return user;
    }

    public LiveData<Exception> getError() {
        return error;
    }

    public void loadUser() {
        error.setValue(null);
        repository.fetchUser(new UserRepository.Callback() {
            @Override
            public void onSuccess(User result) {
                user.postValue(result);
            }

            @Override
            public void onError(Exception exception) {
                error.postValue(exception);
            }
        });
    }

    @Override
    protected void onCleared() {
        repository.shutdown();
    }
}
