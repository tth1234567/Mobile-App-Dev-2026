package edu.hebut.uiexperiment;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ButtonDemoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_button_demo);
        findViewById(R.id.my_normal_button).setOnClickListener(v ->
                Toast.makeText(this, "主程序已启动", Toast.LENGTH_SHORT).show());
        findViewById(R.id.my_image_button).setOnClickListener(v ->
                Toast.makeText(this, "图标按钮触发成功！", Toast.LENGTH_SHORT).show());
    }
}