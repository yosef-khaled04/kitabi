
package com.bya.kitabi.ui.Registration;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.bya.kitabi.R;
import com.bya.kitabi.data.repository.AuthRepository;
import com.bya.kitabi.utils.authUtils.ValidationUtils;
import com.google.firebase.auth.FirebaseUser;

public class SignUpViewModel extends ViewModel {

    private final AuthRepository authRepository;

    private final MutableLiveData<Integer> nameError =
            new MutableLiveData<>();

    private final MutableLiveData<Integer> emailError =
            new MutableLiveData<>();

    private final MutableLiveData<Integer> phoneError =
            new MutableLiveData<>();

    private final MutableLiveData<Integer> passwordError =
            new MutableLiveData<>();

    private final MutableLiveData<String> errorMessage =
            new MutableLiveData<>();

    private final MutableLiveData<Boolean> registerSuccess =
            new MutableLiveData<>(false);

    public SignUpViewModel() {
        authRepository = new AuthRepository();
    }

    public LiveData<Integer> getNameError() {
        return nameError;
    }

    public LiveData<Integer> getEmailError() {
        return emailError;
    }

    public LiveData<Integer> getPhoneError() {
        return phoneError;
    }

    public LiveData<Integer> getPasswordError() {
        return passwordError;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public LiveData<Boolean> getRegisterSuccess() {
        return registerSuccess;
    }

    public LiveData<Boolean> getIsLoading() {
        return authRepository.getLoadingLiveData();
    }

    public void register(String name, String email,
                         String whatsapp, String password) {

        if (Boolean.TRUE.equals(getIsLoading().getValue())) {
            return;
        }

        nameError.setValue(null);
        emailError.setValue(null);
        phoneError.setValue(null);
        passwordError.setValue(null);
        errorMessage.setValue(null);
        registerSuccess.setValue(false);

        if (!ValidationUtils.isValidName(name)) {
            nameError.setValue(R.string.error_invalid_name);
            return;
        }

        if (!ValidationUtils.isValidEmail(email)) {
            emailError.setValue(R.string.error_invalid_email);
            return;
        }

        if (!ValidationUtils.isValidPhone(whatsapp)) {
            phoneError.setValue(R.string.error_invalid_phone);
            return;
        }

        if (!ValidationUtils.isValidPassword(password)) {
            passwordError.setValue(R.string.error_short_password);
            return;
        }

        authRepository.register(
                name,
                email,
                whatsapp,
                password,
                new AuthRepository.AuthCallback() {

                    @Override
                    public void onSuccess(FirebaseUser user) {
                        registerSuccess.setValue(true);
                    }

                    @Override
                    public void onError(String message) {
                        errorMessage.setValue(message);
                    }
                }
        );
    }

    public void clearErrorMessage() {
        errorMessage.setValue(null);
    }

    public void clearRegisterSuccess() {
        registerSuccess.setValue(false);
    }
}
