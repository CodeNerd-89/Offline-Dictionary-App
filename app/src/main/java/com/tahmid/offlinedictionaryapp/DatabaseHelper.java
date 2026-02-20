package com.tahmid.offlinedictionaryapp;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.readystatesoftware.sqliteasset.SQLiteAssetHelper;

public class DatabaseHelper extends SQLiteAssetHelper {
    public DatabaseHelper(Context context) {
        super(context, "dictionary.db",null,1);
    }
    public Cursor getalldata(){
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Dictionary",null);
        return cursor;
    }
    public Cursor getsearchdata(String key){
        SQLiteDatabase db = getReadableDatabase();
        String query = "SELECT * FROM Dictionary WHERE word LIKE '"+key+"%' ORDER BY word ASC"; // Prioritize starts with
        Cursor cursor = db.rawQuery(query,null);
        if (cursor != null && cursor.getCount() > 0) {
            return cursor;
        } else {
            if (cursor != null) {
                cursor.close(); // Close the first cursor if it's not being returned
            }
            // If no results for 'starts with', then search for 'contains'
            query = "SELECT * FROM Dictionary WHERE word LIKE '%"+key+"%' ORDER BY word ASC";
            return db.rawQuery(query,null);
        }
    }

}
