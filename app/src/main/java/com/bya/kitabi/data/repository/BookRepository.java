package com.bya.kitabi.data.repository;

import androidx.annotation.NonNull;

import com.bya.kitabi.data.model.Book;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    public interface SaveCallback {
        void onSuccess(String documentId);
        void onFailure(@NonNull Exception e);
    }

    public interface BooksCallback {
        void onSuccess(@NonNull List<Book> books);
        void onFailure(@NonNull Exception e);
    }

    private static final String COLLECTION_BOOKS = "books";
    private final CollectionReference booksCollection;

    public BookRepository() {
        this(FirebaseFirestore.getInstance());
    }

    public BookRepository(@NonNull FirebaseFirestore firestore) {
        this.booksCollection = firestore.collection(COLLECTION_BOOKS);
    }

    public void saveBook(@NonNull Book book, @NonNull SaveCallback callback) {
        booksCollection
                .add(book)
                .addOnSuccessListener((DocumentReference docRef) -> callback.onSuccess(docRef.getId()))
                .addOnFailureListener(callback::onFailure);
    }

    public void getAllBooks(@NonNull BooksCallback callback) {
        booksCollection
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    List<Book> books = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        Book book = doc.toObject(Book.class);
                        books.add(book);
                    }
                    callback.onSuccess(books);
                })
                .addOnFailureListener(callback::onFailure);
    }
}