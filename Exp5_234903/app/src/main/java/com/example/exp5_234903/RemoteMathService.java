package com.example.exp5_234903;


import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;

public class RemoteMathService extends Service {
    // 实例化 AIDL 自动生成的 Stub (存根)，实现具体的计算逻辑
    private final IMyAidlInterface.Stub mBinder = new IMyAidlInterface.Stub() {
        @Override
        public int add(int a, int b) throws RemoteException {
            return a + b; // 跨进程的加法计算
        }
    };

    @Override
    public IBinder onBind(Intent intent) {
        return mBinder; // 把跨进程的 Binder 交给系统
    }
}