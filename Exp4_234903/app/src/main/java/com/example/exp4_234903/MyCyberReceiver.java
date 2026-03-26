package com.example.exp4_234903;


import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyCyberReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // 接收指定类型的广播消息 [cite: 50]
        if ("com.example.CYBER_BROADCAST".equals(intent.getAction())) {
            Toast.makeText(context, "💥 拦截到系统广播：执行覆盖指令！", Toast.LENGTH_LONG).show();
        }
    }
}
