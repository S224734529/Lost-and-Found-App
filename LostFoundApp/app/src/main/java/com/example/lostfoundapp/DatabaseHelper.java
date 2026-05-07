package com.example.lostfoundapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "lost_found.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_ADVERTS = "adverts";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + TABLE_ADVERTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "post_type TEXT NOT NULL, " +
                "name TEXT NOT NULL, " +
                "phone TEXT NOT NULL, " +
                "description TEXT NOT NULL, " +
                "date TEXT NOT NULL, " +
                "location TEXT NOT NULL, " +
                "category TEXT NOT NULL, " +
                "image_uri TEXT NOT NULL, " +
                "created_at TEXT NOT NULL)";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ADVERTS);
        onCreate(db);
    }

    public boolean insertAdvert(String postType, String name, String phone, String description,
                                String date, String location, String category,
                                String imageUri, String createdAt) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("post_type", postType);
        values.put("name", name);
        values.put("phone", phone);
        values.put("description", description);
        values.put("date", date);
        values.put("location", location);
        values.put("category", category);
        values.put("image_uri", imageUri);
        values.put("created_at", createdAt);

        long result = db.insert(TABLE_ADVERTS, null, values);
        return result != -1;
    }

    public ArrayList<Advert> getAllAdverts() {
        ArrayList<Advert> advertList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ADVERTS + " ORDER BY id DESC", null);

        if (cursor.moveToFirst()) {
            do {
                advertList.add(cursorToAdvert(cursor));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return advertList;
    }

    public ArrayList<Advert> getAdvertsByCategory(String category) {
        ArrayList<Advert> advertList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor;

        if (category.equals("All")) {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_ADVERTS + " ORDER BY id DESC", null);
        } else {
            cursor = db.rawQuery(
                    "SELECT * FROM " + TABLE_ADVERTS + " WHERE category = ? ORDER BY id DESC",
                    new String[]{category}
            );
        }

        if (cursor.moveToFirst()) {
            do {
                advertList.add(cursorToAdvert(cursor));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return advertList;
    }

    public Advert getAdvertById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_ADVERTS + " WHERE id = ?",
                new String[]{String.valueOf(id)}
        );

        Advert advert = null;

        if (cursor.moveToFirst()) {
            advert = cursorToAdvert(cursor);
        }

        cursor.close();
        return advert;
    }

    public boolean deleteAdvert(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_ADVERTS, "id = ?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    private Advert cursorToAdvert(Cursor cursor) {
        return new Advert(
                cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                cursor.getString(cursor.getColumnIndexOrThrow("post_type")),
                cursor.getString(cursor.getColumnIndexOrThrow("name")),
                cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                cursor.getString(cursor.getColumnIndexOrThrow("description")),
                cursor.getString(cursor.getColumnIndexOrThrow("date")),
                cursor.getString(cursor.getColumnIndexOrThrow("location")),
                cursor.getString(cursor.getColumnIndexOrThrow("category")),
                cursor.getString(cursor.getColumnIndexOrThrow("image_uri")),
                cursor.getString(cursor.getColumnIndexOrThrow("created_at"))
        );
    }
}