package edu.hebut.uiexperiment;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MyContextMenuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_context_menu);
        registerForContextMenu(findViewById(R.id.tv_target));
    }
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) {
        menu.setHeaderTitle("调试指令集");
        menu.add(0, 101, 0, "提取当前数据");
        menu.add(0, 102, 0, "清除缓存");
    }
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Toast.makeText(this, "指令执行完毕: " + item.getTitle(), Toast.LENGTH_SHORT).show();
        return true;
    }
}