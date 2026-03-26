package com.example.demo;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.demo.R;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

// 1. 定义接口返回的数据结构
class DetectionResult {
    String status;
    List<Detection> detections;

    static class Detection {
        int class_id;
        String class_name;
        float confidence;
        List<Float> bbox; // [x1, y1, x2, y2]
    }
}

// 2. 定义 Retrofit 网络接口
interface ApiService {
    @Multipart
    @POST("predict")
    Call<ResponseBody> uploadImage(@Part MultipartBody.Part file);
}

public class MainActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    // 模拟器访问电脑本地服务通常用 10.0.2.2
    private static final String BASE_URL = "http://192.168.43.175:8000/";

    private ImageView ivPreview;
    private Button btnSelect, btnDetect;
    private TextView tvStatus;
    private Uri selectedImageUri;
    private Bitmap currentBitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivPreview = findViewById(R.id.iv_preview);
        btnSelect = findViewById(R.id.btn_select);
        btnDetect = findViewById(R.id.btn_detect);
        tvStatus = findViewById(R.id.tv_status);

        // 申请权限
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 100);
        }

        btnSelect.setOnClickListener(v -> openGallery());
        btnDetect.setOnClickListener(v -> uploadImage());
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            selectedImageUri = data.getData();
            try {
                currentBitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), selectedImageUri);
                ivPreview.setImageBitmap(currentBitmap);
                btnDetect.setEnabled(true);
                tvStatus.setText("图片已加载，点击检测");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void uploadImage() {
        if (selectedImageUri == null) return;

        tvStatus.setText("正在上传并检测...");
        btnDetect.setEnabled(false);

        try {
            // 将图片转为字节流
            InputStream inputStream = getContentResolver().openInputStream(selectedImageUri);
            byte[] bytes = getBytes(inputStream);

            RequestBody requestFile = RequestBody.create(MediaType.parse("image/*"), bytes);
            MultipartBody.Part body = MultipartBody.Part.createFormData("file", "image.jpg", requestFile);

            // 创建 Retrofit 实例
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            ApiService service = retrofit.create(ApiService.class);
            Call<ResponseBody> call = service.uploadImage(body);

            call.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (response.isSuccessful()) {
                        try {
                            String jsonString = response.body().string();
                            // 解析 JSON
                            DetectionResult result = new Gson().fromJson(jsonString, DetectionResult.class);
                            // 画框
                            drawBoxes(result.detections);
                            tvStatus.setText("检测完成！");
                        } catch (Exception e) {
                            e.printStackTrace();
                            tvStatus.setText("解析错误: " + e.getMessage());
                        }
                    } else {
                        tvStatus.setText("服务器错误: " + response.code());
                    }
                    btnDetect.setEnabled(true);
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    tvStatus.setText("网络请求失败: " + t.getMessage());
                    btnDetect.setEnabled(true);
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
            tvStatus.setText("文件读取错误");
        }
    }

    // 画框逻辑
    private void drawBoxes(List<DetectionResult.Detection> detections) {
        if (currentBitmap == null) return;

        // 创建一个可变的 Bitmap 用于绘图
        Bitmap mutableBitmap = currentBitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(mutableBitmap);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(5);
        paint.setTextSize(40);

        // 颜色数组：红、绿、蓝、黄
        int[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};

        for (DetectionResult.Detection det : detections) {
            int color = colors[det.class_id % colors.length];
            paint.setColor(color);

            // 绘制矩形框
            List<Float> bbox = det.bbox;
            canvas.drawRect(bbox.get(0), bbox.get(1), bbox.get(2), bbox.get(3), paint);

            // 绘制文字
            paint.setStyle(Paint.Style.FILL);
            canvas.drawText(det.class_name + " " + String.format("%.2f", det.confidence),
                    bbox.get(0), bbox.get(1) - 10, paint);
            paint.setStyle(Paint.Style.STROKE); // 恢复画线模式
        }

        ivPreview.setImageBitmap(mutableBitmap);
    }

    // 辅助方法：流转字节
    private byte[] getBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        int bufferSize = 1024;
        byte[] buffer = new byte[bufferSize];
        int len;
        while ((len = inputStream.read(buffer)) != -1) {
            byteBuffer.write(buffer, 0, len);
        }
        return byteBuffer.toByteArray();
    }
}