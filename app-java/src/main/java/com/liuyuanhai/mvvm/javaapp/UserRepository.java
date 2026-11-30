package com.liuyuanhai.mvvm.javaapp;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserRepository {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public void fetchUser(Callback callback) {
        executor.execute(() -> {
            try {
                Thread.sleep(5_000L);
                callback.onSuccess(new User("张三"));
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                callback.onError(exception);
            }
        });
    }

    public void shutdown() {
        executor.shutdownNow();
    }

    public interface Callback {
        void onSuccess(User user);

        void onError(Exception exception);
    }
}
