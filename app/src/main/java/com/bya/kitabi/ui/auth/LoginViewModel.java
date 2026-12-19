package com.bya.kitabi.ui.auth;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import com.bya.kitabi.data.repository.AuthRepository;
import com.google.firebase.auth.FirebaseUser;

public class LoginViewModel extends ViewModel {

    private final AuthRepository authRepository;

    public LoginViewModel() {
        authRepository = new AuthRepository();
    }

    public LiveData<Boolean> getIsLoading() {
        return authRepository.getLoadingLiveData();
    }

    public LiveData<String> getErrorMessage() {
        return authRepository.getErrorLiveData();
    }

    public LiveData<Boolean> getLoginSuccess() {
        return Transformations.map(authRepository.getUserLiveData(), user -> user != null);
    }

    public boolean isUserLoggedIn() {
        return authRepository.getCurrentUser() != null;
    }

    public void login(String email, String password) {
        authRepository.login(email, password);
    }

    public FirebaseUser getCurrentUser() {
        return authRepository.getCurrentUser();
    }

    public void logout() {
        authRepository.logout();
    }
}