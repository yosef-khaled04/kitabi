package com.bya.kitabi.data.repository;

import androidx.annotation.NonNull;

import com.bya.kitabi.data.model.Book;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;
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

    public ListenerRegistration getAllBooks(@NonNull BooksCallback callback) {
        return booksCollection
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .addSnapshotListener((snapshots, error) -> {
                    if (error != null) {
                        callback.onFailure(error);
                        return;
                    }
                    if (snapshots == null) {
                        callback.onSuccess(new ArrayList<>());
                        return;
                    }

                    List<Book> books = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : snapshots) {
                        Book book = doc.toObject(Book.class);
                        books.add(book);
                    }
                    callback.onSuccess(books);
                });
    }
}