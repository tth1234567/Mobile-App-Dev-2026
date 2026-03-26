package edu.hebut.uiexperiment;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.btn_t1).setOnClickListener(v -> startActivity(new Intent(this, ButtonDemoActivity.class)));
        findViewById(R.id.btn_t2).setOnClickListener(v -> startActivity(new Intent(this, ChoiceDemoActivity.class)));
        findViewById(R.id.btn_t3).setOnClickListener(v -> startActivity(new Intent(this, SpinnerDemoActivity.class)));
        findViewById(R.id.btn_t4).setOnClickListener(v -> startActivity(new Intent(this, ListViewDemoActivity.class)));
        findViewById(R.id.btn_t5).setOnClickListener(v -> startActivity(new Intent(this, TabDemoActivity.class)));
        findViewById(R.id.btn_t6).setOnClickListener(v -> startActivity(new Intent(this, MyContextMenuActivity.class)));
    }
}