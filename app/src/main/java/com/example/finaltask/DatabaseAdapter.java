package com.example.finaltask;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;
public class DatabaseAdapter {
    private DatabaseHelper dbHelper;
    private SQLiteDatabase database;
    public DatabaseAdapter(Context context){
        dbHelper = new DatabaseHelper(context.getApplicationContext());
    }
    public DatabaseAdapter open(){
        database = dbHelper.getWritableDatabase();
        return this;
    }
    public void close(){
        dbHelper.close();
    }
    //-------------------------------------------------------------------------------//
    public List<User> getUsers(){
        List<User> users = new ArrayList<>();
        Cursor cursor=database.query(
                DatabaseHelper.TABLE_USERS,
                new String[]{DatabaseHelper.COLUMN_USER_ID, DatabaseHelper.COLUMN_USER_EMAIL,DatabaseHelper.COLUMN_USER_PASSWORD},
                null,null,null,null,null
        );
        while(cursor.moveToNext()){
            long id=
                    cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_ID));
            String email=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_EMAIL));
            String password=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_PASSWORD));
            users.add(new User(id,email,password));
        }
        cursor.close();
        return users;
    }
    public long insertUser(User user){
        ContentValues cv = new ContentValues();
        cv.put(DatabaseHelper.COLUMN_USER_EMAIL,user.getEmail());
        cv.put(DatabaseHelper.COLUMN_USER_PASSWORD,user.getPassword());
        return database.insert(DatabaseHelper.TABLE_USERS,null,cv);
    }
    public long updateUser(User user){
        ContentValues cv = new ContentValues();
        cv.put(DatabaseHelper.COLUMN_USER_EMAIL,user.getEmail());
        cv.put(DatabaseHelper.COLUMN_USER_PASSWORD,user.getPassword());
        return database.update(
                DatabaseHelper.TABLE_USERS,
                cv,
                DatabaseHelper.COLUMN_USER_ID+"=?",
                new String[]{String.valueOf(user.getId())}
        );
    }
    public long deleteUser(long id){
        return database.delete(
                DatabaseHelper.TABLE_USERS,
                DatabaseHelper.COLUMN_USER_ID+"=?",
                new String[]{String.valueOf(id)}
        );
    }
    public User getUser(long id){
        Cursor cursor=database.query(
                DatabaseHelper.TABLE_USERS,
                null,
                DatabaseHelper.COLUMN_USER_ID+"=?",
                new String[]{String.valueOf(id)},
                null,null,null
        );
        User user = null;
        if(cursor.moveToFirst()){
            String email=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_EMAIL));
            String password=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_PASSWORD));
            user = new User(id,email,password);
        }
        cursor.close();
        return user;
    }
    public User getUserByEmail(String email){
        Cursor cursor=database.query(
                DatabaseHelper.TABLE_USERS,
                null,
                DatabaseHelper.COLUMN_USER_EMAIL+"=?",
                new String[]{String.valueOf(email)},
                null,null,null
        );
        User user = null;
        if(cursor.moveToFirst()){
            long id=
                    cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_ID));
            String password=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_PASSWORD));
            user = new User(id,email,password);
        }
        cursor.close();
        return user;
    }
    public User login(String email,String password) {
        Cursor cursor=database.query(
                DatabaseHelper.TABLE_USERS,
                null,
                DatabaseHelper.COLUMN_USER_EMAIL + " = ? AND " +
                        DatabaseHelper.COLUMN_USER_PASSWORD + " = ?",
                new String[]{String.valueOf(email),String.valueOf(password)},
                null,null,null
        );
        User user = null;
        if(cursor.moveToFirst()){
            long id=
                    cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_ID));
            user = new User(id,email,password);
        }
        cursor.close();
        return user;
    }
    //-------------------------------------------------------------------------------//
    public List<Product> getProducts(long userId){
        List<Product> products = new ArrayList<>();
        Cursor cursor=database.query(
                DatabaseHelper.TABLE_PRODUCTS,
                new String[]{
                        DatabaseHelper.COLUMN_PRODUCT_ID,
                        DatabaseHelper.COLUMN_PRODUCT_USER_ID,
                        DatabaseHelper.COLUMN_PRODUCT_TITLE,
                        DatabaseHelper.COLUMN_PRODUCT_DESCRIPTION,
                        DatabaseHelper.COLUMN_PRODUCT_PRICE,
                        DatabaseHelper.COLUMN_PRODUCT_IS_FAVOURITE,
                        DatabaseHelper.COLUMN_PRODUCT_CREATED_AT,},
                DatabaseHelper.COLUMN_PRODUCT_USER_ID + "=?",
                        new String[]{String.valueOf(userId)},
                null,null,null
        );
        while(cursor.moveToNext()){
            long id=
                    cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_ID));
            String title=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_TITLE));
            String description=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_DESCRIPTION));
            int price =
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_PRICE));
            int isFavourite =
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_IS_FAVOURITE));
            String createdAt =
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_CREATED_AT));
            products.add(new Product(id,userId,title, description, price, isFavourite, createdAt));
        }
        cursor.close();
        return products;
    }
    public List<Product> getFavouriteProducts(long userId){
        List<Product> products = new ArrayList<>();
        Cursor cursor=database.query(
                DatabaseHelper.TABLE_PRODUCTS,
                new String[]{
                        DatabaseHelper.COLUMN_PRODUCT_ID,
                        DatabaseHelper.COLUMN_PRODUCT_USER_ID,
                        DatabaseHelper.COLUMN_PRODUCT_TITLE,
                        DatabaseHelper.COLUMN_PRODUCT_DESCRIPTION,
                        DatabaseHelper.COLUMN_PRODUCT_PRICE,
                        DatabaseHelper.COLUMN_PRODUCT_IS_FAVOURITE,
                        DatabaseHelper.COLUMN_PRODUCT_CREATED_AT,},
                DatabaseHelper.COLUMN_PRODUCT_USER_ID + "=? AND " + DatabaseHelper.COLUMN_PRODUCT_IS_FAVOURITE + "=1",
                        new String[]{String.valueOf(userId)},
                null,null,null
        );
        while(cursor.moveToNext()){
            long id=
                    cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_ID));
            String title=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_TITLE));
            String description=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_DESCRIPTION));
            int price =
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_PRICE));
            int isFavourite =
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_IS_FAVOURITE));
            String createdAt =
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_CREATED_AT));
            products.add(new Product(id,userId,title, description, price, isFavourite, createdAt));
        }
        cursor.close();
        return products;
    }
    public long insertProduct(Product product){
        ContentValues cv = new ContentValues();
        cv.put(DatabaseHelper.COLUMN_PRODUCT_USER_ID,product.getUserId());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_TITLE,product.getTitle());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_DESCRIPTION,product.getDescription());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_PRICE,product.getPrice());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_IS_FAVOURITE,product.getIsFavourite());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_CREATED_AT,product.getCreatedAt());
        return database.insert(DatabaseHelper.TABLE_PRODUCTS,null,cv);
    }
    public long updateProduct(Product product){
        ContentValues cv = new ContentValues();
        cv.put(DatabaseHelper.COLUMN_PRODUCT_USER_ID,product.getUserId());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_TITLE,product.getTitle());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_DESCRIPTION,product.getDescription());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_PRICE,product.getPrice());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_IS_FAVOURITE,product.getIsFavourite());
        cv.put(DatabaseHelper.COLUMN_PRODUCT_CREATED_AT,product.getCreatedAt());
        return database.update(
                DatabaseHelper.TABLE_PRODUCTS,
                cv,
                DatabaseHelper.COLUMN_PRODUCT_ID+"=?",
                new String[]{String.valueOf(product.getId())}
        );
    }
    public long deleteProduct(long id){
        return database.delete(
                DatabaseHelper.TABLE_PRODUCTS,
                DatabaseHelper.COLUMN_PRODUCT_ID+"=?",
                new String[]{String.valueOf(id)}
        );
    }
    public Product getProduct(long id){
        Cursor cursor=database.query(
                DatabaseHelper.TABLE_PRODUCTS,
                null,
                DatabaseHelper.COLUMN_PRODUCT_ID+"=?",
                new String[]{String.valueOf(id)},
                null,null,null
        );
        Product product = null;
        if(cursor.moveToFirst()){
            long userId=
                    cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_USER_ID));
            String title=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_TITLE));
            String description=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_DESCRIPTION));
            int price =
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_PRICE));
            int isFavourite =
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_IS_FAVOURITE));
            String createdAt =
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRODUCT_CREATED_AT));
            product = new Product(id,userId,title, description, price, isFavourite, createdAt);
        }
        cursor.close();
        return product;
    }
}