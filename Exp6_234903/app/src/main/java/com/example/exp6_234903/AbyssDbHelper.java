package com.example.exp6_234903;


import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AbyssDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "AbyssData.db";
    private static final int DATABASE_VERSION = 1;

    public AbyssDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // 创建一张名为 detectors 的表，包含 id (主键) 和 name 字段
        String createTableSql = "CREATE TABLE detectors (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT)";
        db.execSQL(createTableSql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS detectors");
        onCreate(db);
    }
}
