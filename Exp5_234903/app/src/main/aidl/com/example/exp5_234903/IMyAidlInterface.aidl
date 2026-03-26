// IMyAidlInterface.aidl
package com.example.exp5_234903;



interface IMyAidlInterface {
    // 定义一个允许跨进程调用的加法接口
    int add(int a, int b);
}