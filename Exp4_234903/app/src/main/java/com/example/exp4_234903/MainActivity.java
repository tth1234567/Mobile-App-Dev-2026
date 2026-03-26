package com.example.exp4_234903;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tv_result);
        Button btnStart = findViewById(R.id.btn_start_sub);

        // 注册回调，用于获取 SubActivity 的返回值
        ActivityResultLauncher<Intent> launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        String data = result.getData().getStringExtra("RETURN_KEY");
                        tvResult.setText("[数据接收成功] " + data);
                    }
                });

        btnStart.setOnClickListener(v -> {
            // 使用 Intent 启动新的 Activity [cite: 47]
            Intent intent = new Intent(MainActivity.this, SubActivity.class);
            launcher.launch(intent); // 以要求返回值的方式启动 [cite: 48]
        });

        Button btnBroadcast = findViewById(R.id.btn_send_broadcast);
        btnBroadcast.setOnClickListener(v -> {
            // 发送自定义广播
            Intent broadcastIntent = new Intent("com.example.CYBER_BROADCAST");
            // 适配高版本Android的隐式广播限制，指定应用包名
            broadcastIntent.setPackage(getPackageName());
            sendBroadcast(broadcastIntent);
        });
    }

}