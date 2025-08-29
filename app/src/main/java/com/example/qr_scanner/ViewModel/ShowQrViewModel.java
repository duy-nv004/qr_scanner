package com.example.qr_scanner.ViewModel;

import android.app.Application;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

public class ShowQrViewModel extends AndroidViewModel {

    public MutableLiveData<String> qrUrl = new MutableLiveData<>();
    public MutableLiveData<String> toastMessage = new MutableLiveData<>();

    public ShowQrViewModel(@NonNull Application application) {
        super(application);
    }

    public void generateQrUrl(String qrData) {
        String url = "https://api.qrserver.com/v1/create-qr-code/?size=200x200&data=" + qrData;
        qrUrl.setValue(url);
    }

    public Bitmap getBitmapFromView(android.view.View view) {
        Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        view.draw(canvas);
        return bitmap;
    }

    public File saveBitmapToCache(Bitmap bitmap) {
        try {
            File file = new File(getApplication().getExternalCacheDir(), "full_qr_screen.png");
            FileOutputStream outputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
            outputStream.flush();
            outputStream.close();
            return file;
        } catch (Exception e) {
            return null;
        }
    }

    public void saveQrImageToGallery(Bitmap bitmap) {
        new Thread(() -> {
            try {
                String filename = "qr_code_" + System.currentTimeMillis() + ".png";
                ContentValues values = new ContentValues();
                values.put(MediaStore.Images.Media.DISPLAY_NAME, filename);
                values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
                values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/QRCode");

                Uri uri = getApplication().getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                if (uri != null) {
                    OutputStream outStream = getApplication().getContentResolver().openOutputStream(uri);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, outStream);
                    if (outStream != null) outStream.close();

                    toastMessage.postValue("QR code saved to Gallery!");
                } else {
                    toastMessage.postValue("Failed to save image");
                }
            } catch (Exception e) {
                toastMessage.postValue("Download failed");
            }
        }).start();
    }
}
