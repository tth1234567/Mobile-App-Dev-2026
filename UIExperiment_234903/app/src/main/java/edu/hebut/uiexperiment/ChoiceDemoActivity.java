package edu.hebut.uiexperiment;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ChoiceDemoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choice_demo);
        RadioGroup rg = findViewById(R.id.rg_stage);
        CheckBox c1 = findViewById(R.id.cb_1), c2 = findViewById(R.id.cb_2), c3 = findViewById(R.id.cb_3);
        findViewById(R.id.btn_sub).setOnClickListener(v -> {
            String stage = rg.getCheckedRadioButtonId() == R.id.rb_3 ? "大三" : "大四";
            String res = "阶段：" + stage + "\n选项：";
            if(c1.isChecked()) res += "[算法] ";
            if(c2.isChecked()) res += "[竞赛] ";
            if(c3.isChecked()) res += "[游戏]";
            Toast.makeText(this, res, Toast.LENGTH_LONG).show();
        });
    }
}