package com.bya.kitabi.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;


import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;

import java.util.HashMap;
import java.util.Map;

public class AuthRepository {

    private final FirebaseAuth firebaseAuth;
    private final MutableLiveData<FirebaseUser> userLiveData;
    private final MutableLiveData<String> errorLiveData;
    private final MutableLiveData<Boolean> loadingLiveData;

    private final FirebaseFirestore firestore;

    public AuthRepository() {
        firestore = FirebaseFirestore.getInstance();
        firebaseAuth = FirebaseAuth.getInstance();
        userLiveData = new MutableLiveData<>();
        errorLiveData = new MutableLiveData<>();
        loadingLiveData = new MutableLiveData<>(false);

        if (firebaseAuth.getCurrentUser() != null) {
            userLiveData.postValue(firebaseAuth.getCurrentUser());
        }
    }

    public void login(String email, String password) {
        loadingLiveData.setValue(true);
        firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    loadingLiveData.setValue(false);
                    if (task.isSuccessful()) {
                        userLiveData.setValue(firebaseAuth.getCurrentUser());
                    } else {
                        errorLiveData.setValue("البريد الإلكتروني أو كلمة المرور غير صحيحة");
                    }
                });
    }

    public void register(
            String name,
            String email,
            String whatsapp,
            String password,
            AuthCallback callback) {

        loadingLiveData.setValue(true);

        firebaseAuth.createUserWithEmailAndPassword(email, password)

                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {

                        FirebaseUser firebaseUser =
                                firebaseAuth.getCurrentUser();

                        if (firebaseUser == null) {
                            loadingLiveData.setValue(false);
                            callback.onError("حدث خطأ أثناء إنشاء الحساب");
                            return;
                        }

                        String uid = firebaseUser.getUid();

                        Map<String, Object> userData = new HashMap<>();

                        userData.put("uid", uid);
                        userData.put("name", name);
                        userData.put("email", email);
                        userData.put("whatsapp", whatsapp);

                        firestore.collection("users")
                                .document(uid)
                                .set(userData)

                                .addOnSuccessListener(unused -> {

                                    loadingLiveData.setValue(false);

                                    userLiveData.setValue(firebaseUser);

                                    callback.onSuccess(firebaseUser);

                                })

                                .addOnFailureListener(e -> {

                                    loadingLiveData.setValue(false);

                                    callback.onError(
                                            "تم إنشاء الحساب ولكن فشل حفظ البيانات"
                                    );
                                });

                    } else {

                        loadingLiveData.setValue(false);

                        Exception exception = task.getException();

                        if (exception instanceof
                                FirebaseAuthUserCollisionException) {

                            callback.onError(
                                    "البريد الإلكتروني مستخدم بالفعل"
                            );

                        } else if (exception instanceof
                                FirebaseAuthWeakPasswordException) {

                            callback.onError(
                                    "كلمة المرور يجب أن تكون 8 خانات على الأقل"
                            );

                        } else if (exception instanceof
                                FirebaseAuthInvalidCredentialsException) {

                            callback.onError(
                                    "البريد الإلكتروني غير صالح"
                            );

                        } else {

                            callback.onError(
                                    "حدث خطأ أثناء التسجيل، حاول مرة أخرى"
                            );
                        }
                    }
                });
    }

    public void logout() {
        firebaseAuth.signOut();
        userLiveData.setValue(null);
    }

    public FirebaseUser getCurrentUser() {
        return firebaseAuth.getCurrentUser();
    }

    public LiveData<FirebaseUser> getUserLiveData() {
        return userLiveData;
    }

    public LiveData<String> getErrorLiveData() {
        return errorLiveData;
    }

    public LiveData<Boolean> getLoadingLiveData() {
        return loadingLiveData;
    }

    public interface AuthCallback {
        void onSuccess(FirebaseUser user);
        void onError(String message);
    }
}