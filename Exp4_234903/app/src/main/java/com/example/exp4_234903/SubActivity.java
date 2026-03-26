package com.example.exp4_234903;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class SubActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sub);

        Button btnReturn = findViewById(R.id.btn_return_data);
        btnReturn.setOnClickListener(v -> {
            // 准备返回的数据
            Intent returnIntent = new Intent();
            returnIntent.putExtra("RETURN_KEY", "子节点数据已传输");
            setResult(RESULT_OK, returnIntent);
            finish(); // 结束当前 Activity，返回主界面
        });
    }
}