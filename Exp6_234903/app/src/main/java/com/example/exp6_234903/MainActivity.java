package com.example.exp6_234903;


import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    private static final String SP_NAME = "DeepSeaConfig";
    private static final String FILE_NAME = "abyss_data.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initSharedPreferencesDemo();
        initInternalFileDemo();
        initResourceFileDemo();
        initSQLiteDemo();
    }

    // 任务1：SharedPreferences 逻辑 [cite: 73]
    private void initSharedPreferencesDemo() {
        EditText etSpInput = findViewById(R.id.et_sp_input);
        Button btnSpSave = findViewById(R.id.btn_sp_save);
        Button btnSpRead = findViewById(R.id.btn_sp_read);
        TextView tvSpResult = findViewById(R.id.tv_sp_result);

        btnSpSave.setOnClickListener(v -> {
            String input = etSpInput.getText().toString();
            // 获取 SharedPreferences 对象，MODE_PRIVATE 表示只有当前应用可访问
            SharedPreferences sp = getSharedPreferences(SP_NAME, Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sp.edit();
            editor.putString("secret_key", input);
            editor.apply(); // 异步提交
            Toast.makeText(this, "SP保存成功", Toast.LENGTH_SHORT).show();
        });

        btnSpRead.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences(SP_NAME, Context.MODE_PRIVATE);
            // 读取数据，第二个参数是默认值（当找不到该键时返回）
            String result = sp.getString("secret_key", "未找到数据");
            tvSpResult.setText("读取结果：\n" + result);
        });
    }

    // 任务2：内部文件存储逻辑 [cite: 74]
    private void initInternalFileDemo() {
        EditText etFileInput = findViewById(R.id.et_file_input);
        Button btnFileSave = findViewById(R.id.btn_file_save);
        Button btnFileRead = findViewById(R.id.btn_file_read);
        TextView tvFileResult = findViewById(R.id.tv_file_result);

        btnFileSave.setOnClickListener(v -> {
            String content = etFileInput.getText().toString();
            try (FileOutputStream fos = openFileOutput(FILE_NAME, Context.MODE_PRIVATE)) {
                fos.write(content.getBytes());
                Toast.makeText(this, "文件写入成功", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "文件写入失败", Toast.LENGTH_SHORT).show();
            }
        });

        btnFileRead.setOnClickListener(v -> {
            try (FileInputStream fis = openFileInput(FILE_NAME)) {
                byte[] buffer = new byte[fis.available()];
                fis.read(buffer);
                String result = new String(buffer);
                tvFileResult.setText("文件内容：\n" + result);
            } catch (Exception e) {
                e.printStackTrace();
                tvFileResult.setText("读取失败或文件不存在");
            }
        });
    }

    // 任务3：访问 res/raw 资源文件逻辑
    private void initResourceFileDemo() {
        Button btnRawRead = findViewById(R.id.btn_raw_read);
        TextView tvRawResult = findViewById(R.id.tv_raw_result);

        btnRawRead.setOnClickListener(v -> {
            try {
                // R.raw.deep_sea_log 对应你刚才新建的文件
                java.io.InputStream is = getResources().openRawResource(R.raw.deep_sea_log);
                byte[] buffer = new byte[is.available()];
                is.read(buffer);
                is.close();
                tvRawResult.setText("资源文件内容：\n" + new String(buffer));
            } catch (Exception e) {
                e.printStackTrace();
                tvRawResult.setText("读取资源文件失败");
            }
        });
    }

    // 任务4：SQLite 数据库操作逻辑
    private void initSQLiteDemo() {
        EditText etDbName = findViewById(R.id.et_db_name);
        Button btnDbInsert = findViewById(R.id.btn_db_insert);
        Button btnDbQuery = findViewById(R.id.btn_db_query);
        TextView tvDbResult = findViewById(R.id.tv_db_result);

        AbyssDbHelper dbHelper = new AbyssDbHelper(this);

        btnDbInsert.setOnClickListener(v -> {
            String name = etDbName.getText().toString();
            if (!name.isEmpty()) {
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                android.content.ContentValues values = new android.content.ContentValues();
                values.put("name", name);
                db.insert("detectors", null, values);
                android.widget.Toast.makeText(this, "记录插入成功", android.widget.Toast.LENGTH_SHORT).show();
                etDbName.setText(""); // 清空输入框
            }
        });

        btnDbQuery.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            // 查询所有记录
            android.database.Cursor cursor = db.query("detectors", null, null, null, null, null, null);
            StringBuilder sb = new StringBuilder("数据库记录：\n");
            while (cursor.moveToNext()) {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                sb.append("ID: ").append(id).append(", 代号: ").append(name).append("\n");
            }
            cursor.close();
            tvDbResult.setText(sb.toString());
        });
    }

}