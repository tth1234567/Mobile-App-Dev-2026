package edu.hebut.ActivityLifeCycle;

import android.os.Bundle;
import android.util.Log; // 别忘了这行导入
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityLifeCycle extends AppCompatActivity { // 这里应该是你改名后的类名

    // 1. 定义一个TAG，方便我们在LogCat中过滤查找
    private static final String TAG = "LifeCycleTest";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 2. 在原有代码的最后加上 onCreate 的日志
        Log.d(TAG, "onCreate: Activity正在被创建，完成初始化");
    }

    // 3. 在 onCreate 方法外面，大括号里面，添加其他生命周期方法
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Activity正在启动，即将对用户可见");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: Activity获取到焦点，现在可以与用户交互啦");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: Activity正在暂停，即将失去焦点被部分遮挡");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Activity即将停止，已经完全不可见了");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Activity即将被销毁（比如按了返回键退出程序）");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart: Activity从后台重新回到了前台，正在重新启动");
    }
}