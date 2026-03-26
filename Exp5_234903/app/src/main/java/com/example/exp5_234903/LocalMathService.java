package com.example.exp5_234903;



import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;

public class LocalMathService extends Service {
    // 1. 创建一个 LocalBinder 内部类，提供给 Activity 调用
    public class LocalBinder extends Binder {
        public LocalMathService getService() {
            return LocalMathService.this;
        }
    }

    private final IBinder binder = new LocalBinder();

    @Override
    public IBinder onBind(Intent intent) {
        return binder; // 绑定时返回这个 Binder 实例
    }

    // 2. 核心业务方法：提供加法计算
    public int addNumbers(int a, int b) {
        return a + b;
    }
}