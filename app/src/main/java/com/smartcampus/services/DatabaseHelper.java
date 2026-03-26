package com.smartcampus.services;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "SmartCampus.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USERS = "Users";
    private static final String TABLE_PRODUCTS = "Products";
    private static final String TABLE_ANNOUNCEMENTS = "Announcements";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsers = "CREATE TABLE " + TABLE_USERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT NOT NULL, " +
                "password TEXT NOT NULL)";

        String createProducts = "CREATE TABLE " + TABLE_PRODUCTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "description TEXT, " +
                "price REAL NOT NULL, " +
                "category TEXT NOT NULL)";

        String createAnnouncements = "CREATE TABLE " + TABLE_ANNOUNCEMENTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "content TEXT NOT NULL, " +
                "date TEXT NOT NULL)";

        db.execSQL(createUsers);
        db.execSQL(createProducts);
        db.execSQL(createAnnouncements);

        insertSampleData(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        ContentValues values = new ContentValues();

        values.put("username", "student");
        values.put("password", "12345");
        db.insert(TABLE_USERS, null, values);

        String[][] products = {
                {"Laptop", "High-performance laptop for students", "2500.00", "Electronics"},
                {"Wireless Mouse", "Ergonomic wireless mouse", "45.00", "Electronics"},
                {"USB Flash Drive", "64GB storage capacity", "25.00", "Electronics"},
                {"Notebook Set", "Pack of 5 college ruled notebooks", "15.00", "Stationery"},
                {"Pen Set", "Blue and black ink pens", "8.00", "Stationery"},
                {"Scientific Calculator", "Advanced calculator for mathematics", "65.00", "Stationery"},
                {"Backpack", "Durable student backpack", "55.00", "Accessories"},
                {"Water Bottle", "Insulated steel bottle", "20.00", "Accessories"}
        };

        for (String[] product : products) {
            values.clear();
            values.put("name", product[0]);
            values.put("description", product[1]);
            values.put("price", product[2]);
            values.put("category", product[3]);
            db.insert(TABLE_PRODUCTS, null, values);
        }

        String[][] announcements = {
                {"Welcome to New Semester", "We welcome all students to the new academic semester. Wishing you success in your studies.", getCurrentDate()},
                {"Library Hours Extended", "The university library will now be open until 10 PM on weekdays to support student learning.", getCurrentDate()},
                {"Career Fair Next Week", "Join us for the annual career fair featuring top companies. Register at the student affairs office.", getCurrentDate()}
        };

        for (String[] announcement : announcements) {
            values.clear();
            values.put("title", announcement[0]);
            values.put("content", announcement[1]);
            values.put("date", announcement[2]);
            db.insert(TABLE_ANNOUNCEMENTS, null, values);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ANNOUNCEMENTS);
        onCreate(db);
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null,
                "username=? AND password=?",
                new String[]{username, password}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS, null);

        if (cursor.moveToFirst()) {
            do {
                Product product = new Product(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getDouble(3),
                        cursor.getString(4)
                );
                products.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return products;
    }

    public List<Product> getProductsByCategory(String category) {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PRODUCTS, null, "category=?",
                new String[]{category}, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Product product = new Product(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getDouble(3),
                        cursor.getString(4)
                );
                products.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return products;
    }

    public List<Announcement> getAllAnnouncements() {
        List<Announcement> announcements = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ANNOUNCEMENTS + " ORDER BY id DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Announcement announcement = new Announcement(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3)
                );
                announcements.add(announcement);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return announcements;
    }

    public boolean addAnnouncement(String title, String content) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("content", content);
        values.put("date", getCurrentDate());
        long result = db.insert(TABLE_ANNOUNCEMENTS, null, values);
        return result != -1;
    }

    private String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        return sdf.format(new Date());
    }
}

class Product implements java.io.Serializable {
    int id;
    String name;
    String description;
    double price;
    String category;

    public Product(int id, String name, String description, double price, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }
}

class Announcement {
    int id;
    String title;
    String content;
    String date;

    public Announcement(int id, String title, String content, String date) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.date = date;
    }
}