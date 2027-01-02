package com.bya.kitabi.ui.home;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.bya.kitabi.data.model.Book;
import com.bya.kitabi.data.repository.BookRepository;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.List;

public class HomeViewModel extends ViewModel {

    private final BookRepository bookRepository;
    private final MutableLiveData<List<Book>> booksLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();
    private ListenerRegistration booksListener;

    public HomeViewModel() {
        bookRepository = new BookRepository();
    }

    public LiveData<List<Book>> getBooksLiveData() {
        return booksLiveData;
    }

    public LiveData<String> getErrorLiveData() {
        return errorLiveData;
    }

    public void startListeningToBooks() {
        if (booksListener != null) {
            return; // الـ Listener شغال بالفعل
        }
        booksListener = bookRepository.getAllBooks(new BookRepository.BooksCallback() {
            @Override
            public void onSuccess(@NonNull List<Book> books) {
                booksLiveData.setValue(books);
            }

            @Override
            public void onFailure(@NonNull Exception e) {
                errorLiveData.setValue(e.getLocalizedMessage());
            }
        });
    }

    public void stopListeningToBooks() {
        if (booksListener != null) {
            booksListener.remove();
            booksListener = null;
        }
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        stopListeningToBooks();
    }
}