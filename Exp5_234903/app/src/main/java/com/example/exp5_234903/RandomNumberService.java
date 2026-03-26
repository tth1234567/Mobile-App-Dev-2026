package com.example.exp5_234903;


import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.Random;

public class RandomNumberService extends Service {
    private boolean isRunning = false;
    private Thread randomThread;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // 每次点击启动服务都会走这里
        if (!isRunning) {
            isRunning = true;
            // 启动子线程产生随机数
            randomThread = new Thread(new Runnable() {
                @Override
                public void run() {
                    Random random = new Random();
                    while (isRunning) {
                        try {
                            int randomNum = random.nextInt(100); // 生成0-99的随机数
                            // 通过广播将数据发送给主 Activity (跨线程通信的一种方式)
                            Intent broadcastIntent = new Intent("UPDATE_UI_ACTION");
                            broadcastIntent.putExtra("RANDOM_NUM", randomNum);
                            sendBroadcast(broadcastIntent);

                            Thread.sleep(1000); // 挂起线程1秒
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
            randomThread.start();
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        isRunning = false; // 停止线程循环
        if (randomThread != null) {
            randomThread.interrupt(); // 中断线程
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        // 任务3绑定服务才会用到这个，目前返回 null
        return null;
    }
}