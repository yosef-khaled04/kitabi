package com.bya.kitabi.data.repository;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.bya.kitabi.BuildConfig;

import java.io.IOException;
import java.util.UUID;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class StorageRepository {

    // النتيجة بترجع للشاشة عن طريق هاد الـ interface
    public interface UploadCallback {
        void onSuccess(String imageUrl);
        void onError(String message);
    }

    private static final String TAG = "StorageRepository";
    private static final String BUCKET = "book-images";

    private final OkHttpClient client = new OkHttpClient();
    // عشان نرجع النتيجة على الـ Main Thread (الواجهة)
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public void uploadImage(byte[] imageBytes, String mimeType, UploadCallback callback) {
        // اسم عشوائي للصورة عشان ما تتكرر الأسماء
        String extension = "image/png".equals(mimeType) ? ".png" : ".jpg";
        String fileName = UUID.randomUUID().toString() + extension;

        String uploadUrl = BuildConfig.SUPABASE_URL
                + "/storage/v1/object/" + BUCKET + "/" + fileName;

        RequestBody body = RequestBody.create(imageBytes, MediaType.parse(mimeType));

        Request request = new Request.Builder()
                .url(uploadUrl)
                .addHeader("apikey", BuildConfig.SUPABASE_KEY)
                .post(body)
                .build();

        // enqueue = الطلب بيشتغل بالخلفية وما بيعلّق التطبيق
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e(TAG, "Upload failed", e);
                mainHandler.post(() ->
                        callback.onError("تعذر الاتصال بالخادم، تأكد من الإنترنت"));
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                int code = response.code();
                String responseText = response.body() != null ? response.body().string() : "";
                response.close();

                if (code >= 200 && code < 300) {
                    // رابط الصورة العام (الـ bucket عام)
                    String publicUrl = BuildConfig.SUPABASE_URL
                            + "/storage/v1/object/public/" + BUCKET + "/" + fileName;
                    Log.d(TAG, "Uploaded: " + publicUrl);
                    mainHandler.post(() -> callback.onSuccess(publicUrl));
                } else {
                    Log.e(TAG, "Upload error " + code + ": " + responseText);
                    mainHandler.post(() ->
                            callback.onError("فشل رفع الصورة (" + code + ")"));
                }
            }
        });
    }
}