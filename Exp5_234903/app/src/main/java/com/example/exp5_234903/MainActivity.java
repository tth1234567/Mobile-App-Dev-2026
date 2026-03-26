package com.example.exp5_234903;


import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// ... (保留你之前任务1和2的全局变量和代码)

public class MainActivity extends AppCompatActivity {

    // 任务3 变量
    private LocalMathService localService;
    private boolean isLocalBound = false;

    // 任务4 变量
    private IMyAidlInterface remoteService;
    private boolean isRemoteBound = false;

    // 1. 本地服务的连接回调
    private ServiceConnection localConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName className, IBinder service) {
            LocalMathService.LocalBinder binder = (LocalMathService.LocalBinder) service;
            localService = binder.getService();
            isLocalBound = true;
        }
        @Override
        public void onServiceDisconnected(ComponentName arg0) {
            isLocalBound = false;
        }
    };

    // 2. 远程跨进程服务的连接回调
    private ServiceConnection remoteConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            // 将底层的 IBinder 转换成跨进程的 AIDL 接口
            remoteService = IMyAidlInterface.Stub.asInterface(service);
            isRemoteBound = true;
        }
        @Override
        public void onServiceDisconnected(ComponentName name) {
            remoteService = null;
            isRemoteBound = false;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ... (保留任务1和2的绑定和启动代码) ...

        // 绑定任务3和任务4的服务
        Intent intentLocal = new Intent(this, LocalMathService.class);
        bindService(intentLocal, localConnection, Context.BIND_AUTO_CREATE);

        Intent intentRemote = new Intent(this, RemoteMathService.class);
        bindService(intentRemote, remoteConnection, Context.BIND_AUTO_CREATE);

        // 获取 UI 控件
        EditText etNum1 = findViewById(R.id.et_num1);
        EditText etNum2 = findViewById(R.id.et_num2);
        Button btnLocal = findViewById(R.id.btn_local_math);
        Button btnRemote = findViewById(R.id.btn_remote_math);

        // 点击本地计算
        btnLocal.setOnClickListener(v -> {
            if (isLocalBound && !etNum1.getText().toString().isEmpty() && !etNum2.getText().toString().isEmpty()) {
                int a = Integer.parseInt(etNum1.getText().toString());
                int b = Integer.parseInt(etNum2.getText().toString());
                int result = localService.addNumbers(a, b);
                Toast.makeText(this, "本地计算结果: " + result, Toast.LENGTH_SHORT).show();
            }
        });

        // 点击跨进程计算
        btnRemote.setOnClickListener(v -> {
            if (isRemoteBound && !etNum1.getText().toString().isEmpty() && !etNum2.getText().toString().isEmpty()) {
                try {
                    int a = Integer.parseInt(etNum1.getText().toString());
                    int b = Integer.parseInt(etNum2.getText().toString());
                    int result = remoteService.add(a, b); // 调用跨进程方法
                    Toast.makeText(this, "跨进程AIDL计算结果: " + result, Toast.LENGTH_SHORT).show();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 解绑服务
        if (isLocalBound) unbindService(localConnection);
        if (isRemoteBound) unbindService(remoteConnection);
    }
}