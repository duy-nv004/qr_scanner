package com.example.qr_scanner.View;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.net.wifi.WifiNetworkSpecifier;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.ContactsContract;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.qr_scanner.CustomScannerActivity;
import com.example.qr_scanner.Fragment.FragmentGenerate;
import com.example.qr_scanner.Fragment.FragmentHistory;
import com.example.qr_scanner.Fragment.FragmentHome;
import com.example.qr_scanner.Model.Item_history;
import com.example.qr_scanner.Model.Product;
import com.example.qr_scanner.ProductDetailActivity;
import com.example.qr_scanner.R;
import com.example.qr_scanner.Repository.ApiService;
import com.example.qr_scanner.Retrofit.ApiClient;
import com.example.qr_scanner.ViewModel.HomeViewModel;
import com.example.qr_scanner.database.History_database;
import com.example.qr_scanner.databinding.ActivityHomeBinding;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;


import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeActivity extends AppCompatActivity {
    private ActivityHomeBinding binding;
    private HomeViewModel homeViewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        if (savedInstanceState == null) {
            loadFragment(new FragmentHome());
        }

        binding.btnNav.getMenu().setGroupCheckable(0, true, false);
        for (int i = 0; i < binding.btnNav.getMenu().size(); i++) {
            binding.btnNav.getMenu().getItem(i).setChecked(false);
        }
        binding.btnNav.getMenu().setGroupCheckable(0, true, true);
        binding.btnNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.generate_qr) {
                loadFragment(new FragmentGenerate());
            } else if (itemId == R.id.history) {
                loadFragment(new FragmentHistory());
            } else
            {
                loadFragment(new FragmentHome());
            }
            return true;
        });

        binding.fltScanner.setOnClickListener(view -> showScanOptionsDialog());

    }
    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentLayout, fragment)
                .commit();
    }
    private void scanQRCode() {
        ScanOptions options = new ScanOptions();
        options.setDesiredBarcodeFormats(ScanOptions.QR_CODE);
        options.setPrompt("Scan a QR Code");
        options.setCameraId(0);
        options.setBeepEnabled(true);
        options.setBarcodeImageEnabled(true);
        options.setOrientationLocked(true);
        options.setCaptureActivity(CustomScannerActivity.class);
        qrCodeLauncher.launch(options);
    }
    private void showScanOptionsDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Chọn phương thức quét")
                .setItems(new CharSequence[]{"Quét bằng camera", "Chọn ảnh từ thư viện"}, (dialog, which) -> {
                    if (which == 0) {
                        scanQRCode();
                    } else {
                        selectImageFromGallery();
                    }
                })
                .show();
    }

    private void selectImageFromGallery(){
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        galleryLauncher.launch(intent);
    }
    private final ActivityResultLauncher<Intent> galleryLauncher =
        registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                Uri imageUri = result.getData().getData();
                decodeBarcodeFromImage(imageUri);
            }
        });
    private void decodeBarcodeFromImage(Uri imageUri) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(imageUri);
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
            int width = bitmap.getWidth(), height = bitmap.getHeight();
            int[] pixels = new int[width * height];
            bitmap.getPixels(pixels, 0, width, 0, 0, width, height);

            RGBLuminanceSource source = new RGBLuminanceSource(width, height, pixels);
            BinaryBitmap binaryBitmap = new BinaryBitmap(new HybridBinarizer(source));

            MultiFormatReader reader = new MultiFormatReader();
            Result result = reader.decode(binaryBitmap);
            if (result != null) {
                fetchProductInfo(result.getText());
            } else {
                Toast.makeText(this, "Không tìm thấy mã trong ảnh", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Không thể đọc mã từ ảnh", Toast.LENGTH_SHORT).show();
        }
    }
    private final ActivityResultLauncher<ScanOptions> qrCodeLauncher =
            registerForActivityResult(new ScanContract(), result -> {
                if (result.getContents() != null) {
                    fetchProductInfo(result.getContents());
                } else {
                    Toast.makeText(this, "No QR Code scanned", Toast.LENGTH_SHORT).show();
                }
            });

    private void fetchProductInfo(String qrCode) {
        if (qrCode.startsWith("https://fakestoreapi.com/products/")) {
//            String productIdStr = qrCode.replace("https://fakestoreapi.com/products/", "");
//            if (!productIdStr.matches("\\d+")) {
//                Toast.makeText(this, "QR Code không hợp lệ! Vui lòng quét lại.", Toast.LENGTH_SHORT).show();
//                return;
//            }
            homeViewModel.fetchProductFromQRCode(qrCode);

            // Quan sát sự thay đổi của LiveData trong ViewModel để nhận kết quả
            homeViewModel.getProductLiveData().observe(this, new Observer<>() {
                @Override
                public void onChanged(Product product) {
                    if (product != null) {
                        // Nếu sản phẩm có dữ liệu, chuyển đến màn hình chi tiết sản phẩm
                        Intent intent = new Intent(HomeActivity.this, ProductDetailActivity.class);
                        intent.putExtra("name", product.getTitle());
                        intent.putExtra("price", String.valueOf(product.getPrice()));
                        intent.putExtra("description", product.getDescription());
                        intent.putExtra("image", product.getImage());
                        intent.putExtra("category", product.getCategory());
                        startActivity(intent);
                    } else {
                        // Nếu không tìm thấy sản phẩm, hiển thị thông báo lỗi
                        Toast.makeText(HomeActivity.this, "Không tìm thấy sản phẩm", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            // Quan sát sự thay đổi của LiveData cho lỗi nếu có
            homeViewModel.getErrorMessage().observe(this, new Observer<String>() {
                @Override
                public void onChanged(String errorMessage) {
                    if (errorMessage != null && !errorMessage.isEmpty()) {
                        Toast.makeText(HomeActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                    }
                }
            });

        } else if (qrCode.startsWith("http://") || qrCode.startsWith("https://")) {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(qrCode));
            startActivity(browserIntent);
        } else if (qrCode.startsWith("WIFI:")) {
            Toast.makeText(this, qrCode, Toast.LENGTH_SHORT).show();
            connectToWifiFromQR(qrCode);
        }else if (qrCode.startsWith("MATMSG")) {

            Pattern pattern = Pattern.compile("MATMSG:TO:(.*?);SUB:(.*?);BODY:(.*?);;");
            Matcher matcher = pattern.matcher(qrCode);

            if (matcher.find()) {
                String to = matcher.group(1);
                String subject = matcher.group(2);
                String body = matcher.group(3);
                sendEmail(to,subject,body);
            }

        }
        else if (qrCode.startsWith("tel")) {
            Pattern pattern = Pattern.compile("tel:\\+84(\\d+);name:(.*?);;"); // fix đầu số +84
            Matcher matcher = pattern.matcher(qrCode);
            if (matcher.find()) {
                String phone = matcher.group(1);
                String name = matcher.group(2);

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("Thông tin liên hệ");
                builder.setMessage("Tên: " + name + "\nSố điện thoại: +84" + phone);
                builder.setPositiveButton("Gọi điện", (dialog, which) -> {
                    callNumberPhone(phone); // Gọi hàm gọi điện
                });
                builder.setNegativeButton("Thêm vào danh bạ", (dialog, which) -> {
                    addNewContact(phone, name); // Gọi hàm thêm vào danh bạ
                });
                builder.setNeutralButton("Hủy", null);
                builder.show();
            }
        }

        else if (qrCode.startsWith("SMSTO:")) {
            Pattern pattern = Pattern.compile("SMSTO:\\+84(\\d+):(.*)");
            Matcher matcher = pattern.matcher(qrCode);
            if (matcher.find()){
                String phone = matcher.group(1);
                String message = matcher.group(2);
                    sendSMS(phone,message);
            }
        }
        else {
            Toast.makeText(this, qrCode, Toast.LENGTH_SHORT).show();
        }

        String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        Item_history item = new Item_history(qrCode, currentDate);

        History_database.databaseWriteExecutor.execute(() -> {
            History_database.getDatabase(getApplicationContext())
                    .itemHistoryDao()
                    .insertHistory(item);
        });
    }
    private void connectToWifiFromQR(String qrCode) {
        String ssid = null;
        String password = null;
        String encryptionType = null;

        String[] parts = qrCode.substring(5).split(";");
        for (String part : parts) {
            if (part.startsWith("S:")) {
                ssid = part.substring(2);
            } else if (part.startsWith("P:")) {
                password = part.substring(2);
            } else if (part.startsWith("T:")) {
                encryptionType = part.substring(2);
            }
        }

        if (ssid == null || encryptionType == null) {
            Toast.makeText(this, "QR Wi-Fi không hợp lệ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            WifiNetworkSpecifier specifier = new WifiNetworkSpecifier.Builder()
                    .setSsid(ssid)
                    .setWpa2Passphrase(password)
                    .build();

            NetworkRequest request = new NetworkRequest.Builder()
                    .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
                    .setNetworkSpecifier(specifier)
                    .build();

            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() {
                @Override
                public void onAvailable(Network network) {
                    super.onAvailable(network);
                    connectivityManager.bindProcessToNetwork(network);
                    runOnUiThread(() ->
                            Toast.makeText(HomeActivity.this, "Đã kết nối thành công ", Toast.LENGTH_SHORT).show());
                }

                @Override
                public void onUnavailable() {
                    super.onUnavailable();
                    runOnUiThread(() ->
                            Toast.makeText(HomeActivity.this, "Kết nối Wi-Fi thất bại", Toast.LENGTH_SHORT).show());
                }
            };

            connectivityManager.requestNetwork(request, networkCallback);
        } else {
            Toast.makeText(this, "Tự động kết nối Wi-Fi chỉ hỗ trợ từ Android 10 trở lên", Toast.LENGTH_LONG).show();
        }
    }
    private void sendEmail(String to, String subject, String body) {
        try {
            String uriText = "mailto:" + Uri.encode(to) +
                    "?subject=" + Uri.encode(subject) +
                    "&body=" + Uri.encode(body);

            Uri uri = Uri.parse(uriText);
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO, uri);
            startActivity(Intent.createChooser(emailIntent, "Chọn ứng dụng gửi email"));
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Không thể gửi email", Toast.LENGTH_SHORT).show();
        }
    }
    private void callNumberPhone(String phone) {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CALL_PHONE}, 101);
            return;
        }

        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + phone));
        startActivity(intent);
    }

    private void addNewContact(String phone,String name) {
        Intent intent = new Intent(ContactsContract.Intents.Insert.ACTION);
        intent.setType(ContactsContract.RawContacts.CONTENT_TYPE);
        intent.putExtra(ContactsContract.Intents.Insert.NAME, name);
        intent.putExtra(ContactsContract.Intents.Insert.PHONE, "+84" + phone);
        startActivity(intent);
    }
    private void sendSMS(String phone, String message) {
        try {
            Uri uri = Uri.parse("smsto:" + phone);
            Intent intent = new Intent(Intent.ACTION_SENDTO,uri);
            intent.putExtra("sms-body",message);
            startActivity(Intent.createChooser(intent,"Chọn ứng dụng gửi tin nhắn sms"));
        }catch (Exception e){
            e.printStackTrace();
            Toast.makeText(this, "Không thể gửi SMS", Toast.LENGTH_SHORT).show();
        }
    }

}