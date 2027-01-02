package com.bya.kitabi.ui.home;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bya.kitabi.data.model.Book;
import com.bya.kitabi.databinding.ItemBookAdBinding;

import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private List<Book> books = new ArrayList<>();

    public void setBooks(List<Book> newBooks) {
        this.books = (newBooks != null) ? newBooks : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemBookAdBinding binding = ItemBookAdBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new BookViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book book = books.get(position);
        holder.binding.tvBookTitle.setText(book.getTitle());
        holder.binding.tvBookPrice.setText(book.getPrice() + " ₪");
        holder.binding.tvBookRegion.setText(book.getRegion());

        // جلب أول رابط صورة من القائمة (إذا كانت غير فارغة)
        String firstImageUrl = null;
        if (book.getImageUrls() != null && !book.getImageUrls().isEmpty()) {
            firstImageUrl = book.getImageUrls().get(0);
        }

        Glide.with(holder.itemView.getContext())
                .load(firstImageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(holder.binding.ivBookPhoto);
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        final ItemBookAdBinding binding;

        BookViewHolder(ItemBookAdBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}