package com.kafi.app.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.HashSet;
import java.util.Set;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "kafi_progress.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_PROGRESS = "progress";
    private static final String COLUMN_LEVEL_ID = "level_id";
    private static final String COLUMN_COMPLETED = "completed";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_PROGRESS + " (" +
                COLUMN_LEVEL_ID + " TEXT PRIMARY KEY, " +
                COLUMN_COMPLETED + " INTEGER DEFAULT 0)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROGRESS);
        onCreate(db);
    }

    public void markLevelCompleted(String levelId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_LEVEL_ID, levelId);
        values.put(COLUMN_COMPLETED, 1);
        db.insertWithOnConflict(TABLE_PROGRESS, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    public Set<String> getCompletedLevels() {
        Set<String> completedLevels = new HashSet<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PROGRESS, new String[]{COLUMN_LEVEL_ID},
                COLUMN_COMPLETED + "=?", new String[]{"1"}, null, null, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                completedLevels.add(cursor.getString(0));
            }
            cursor.close();
        }
        db.close();
        return completedLevels;
    }
}
