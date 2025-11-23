package com.example.finaltask;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "mystore.db";
    private static final int SCHEMA = 1;

    static final String TABLE_USERS = "users";
    public static final String COLUMN_USER_ID = "_id";
    public static final String COLUMN_USER_EMAIL = "email";
    public static final String COLUMN_USER_PASSWORD = "password";

    static final String TABLE_PRODUCTS = "products";
    public static final String COLUMN_PRODUCT_ID = "_id";
    public static final String COLUMN_PRODUCT_USER_ID = "user_id";
    public static final String COLUMN_PRODUCT_TITLE = "title";
    public static final String COLUMN_PRODUCT_DESCRIPTION = "description";
    public static final String COLUMN_PRODUCT_PRICE = "price";
    public static final String COLUMN_PRODUCT_IS_FAVOURITE = "is_favourite";
    public static final String COLUMN_PRODUCT_CREATED_AT = "created_at";
    public DatabaseHelper(Context context) {
        super(context,DATABASE_NAME,null,SCHEMA);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS +
                "(" + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_USER_EMAIL + " TEXT, " +
                COLUMN_USER_PASSWORD + " TEXT);");

        db.execSQL("INSERT INTO "+ TABLE_USERS +
                " (" + COLUMN_USER_EMAIL + ", " + COLUMN_USER_PASSWORD +") " +
                "VALUES " +
                "('myemail@gmail.com', '11111111');");

        db.execSQL("CREATE TABLE " + TABLE_PRODUCTS +
                "(" + COLUMN_PRODUCT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_PRODUCT_USER_ID + " INTERGER, " +
                COLUMN_PRODUCT_TITLE + " TEXT, " +
                COLUMN_PRODUCT_DESCRIPTION + " TEXT, " +
                COLUMN_PRODUCT_PRICE + " INTEGER, " +
                COLUMN_PRODUCT_IS_FAVOURITE + " INTEGER, " +
                COLUMN_PRODUCT_CREATED_AT + " TEXT, " +
                "FOREIGN KEY (" + COLUMN_PRODUCT_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + ") ON DELETE CASCADE ON UPDATE NO ACTION);");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS "+TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS "+TABLE_PRODUCTS);
        onCreate(db);
    }
}
