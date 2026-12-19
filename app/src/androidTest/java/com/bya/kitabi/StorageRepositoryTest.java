package com.bya.kitabi;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.bya.kitabi.data.repository.StorageRepository;

import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.ByteArrayOutputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@RunWith(AndroidJUnit4.class)
public class StorageRepositoryTest {

    @Test
    public void uploadImage_returnsPublicUrl() throws InterruptedException {
        // 1) نعمل صورة تجريبية صغيرة (مربع لونه أخضر)
        Bitmap bitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        bitmap.eraseColor(Color.parseColor("#0E756E"));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);

        // 2) نستنى النتيجة لأنه الرفع بيصير بالخلفية
        CountDownLatch latch = new CountDownLatch(1);
        final String[] url = new String[1];
        final String[] error = new String[1];

        new StorageRepository().uploadImage(out.toByteArray(), "image/png",
                new StorageRepository.UploadCallback() {
                    @Override
                    public void onSuccess(String imageUrl) {
                        url[0] = imageUrl;
                        latch.countDown();
                    }

                    @Override
                    public void onError(String message) {
                        error[0] = message;
                        latch.countDown();
                    }
                });

        // 3) نتأكد من النتيجة
        assertTrue("انتهى الوقت بدون رد", latch.await(30, TimeUnit.SECONDS));
        assertNull("فشل الرفع: " + error[0], error[0]);
        assertNotNull(url[0]);
        assertTrue(url[0].contains("/storage/v1/object/public/book-images/"));

        Log.d("StorageTest", "Image URL: " + url[0]);
    }
}