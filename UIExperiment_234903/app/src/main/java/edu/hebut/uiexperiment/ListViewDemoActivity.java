package edu.hebut.uiexperiment;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ListViewDemoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view_demo);
        String[] csTheory = {"体系结构 (Addressing modes等)", "编译原理 (Production rules)", "数据库理论 (Schemas)", "软件与 Web 开发实践", "算法导论"};
        ListView lv = findViewById(R.id.my_list);
        lv.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, csTheory));
        lv.setOnItemClickListener((p, v, pos, id) -> Toast.makeText(this, "展开复习: " + csTheory[pos], Toast.LENGTH_SHORT).show());
    }
}