package edu.hebut.uiexperiment;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

public class TabDemoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tab_demo);
        View l1 = findViewById(R.id.layout01), l2 = findViewById(R.id.layout02), l3 = findViewById(R.id.layout03);
        ((RadioGroup)findViewById(R.id.rg_tabs)).setOnCheckedChangeListener((g, id) -> {
            l1.setVisibility(id == R.id.t_1 ? View.VISIBLE : View.GONE);
            l2.setVisibility(id == R.id.t_2 ? View.VISIBLE : View.GONE);
            l3.setVisibility(id == R.id.t_3 ? View.VISIBLE : View.GONE);
        });
    }
}