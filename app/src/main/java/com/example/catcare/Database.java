package com.example.catcare;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import androidx.annotation.Nullable;

public class Database extends SQLiteOpenHelper {

    public static final String databaseName = "CatCare.db";

    public Database(@Nullable Context context) {
        super(context, "CatCare.db", null, 4);
    }


    @Override
    public void onCreate(SQLiteDatabase MyDatabase) {
        MyDatabase.execSQL("create Table All_users(Email TEXT primary key,Password TEXT)");
        MyDatabase.execSQL("create Table Products(id INTEGER primary key autoincrement, name TEXT, price REAL)");
        MyDatabase.execSQL("create Table Cart(id INTEGER primary key autoincrement, user_email TEXT, product_id INTEGER, quantity INTEGER," +
                " FOREIGN KEY(user_email) REFERENCES All_users(Email), FOREIGN KEY(product_id) REFERENCES products(id))");
        MyDatabase.execSQL("create Table Services( service_id INTEGER primary key autoincrement, name TEXT, price REAL)");
        MyDatabase.execSQL("create Table Smart_Collar( collar_id INTEGER primary key autoincrement, userEmail TEXT, Temperature REAL,HPulse INTEGER," +
                "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,FOREIGN KEY (userEmail) REFERENCES users(Email))");

    }

    @Override
    public void onUpgrade(SQLiteDatabase MyDatabase, int oldVersion, int newVersion) {
        MyDatabase.execSQL("drop Table if exists All_users");
        MyDatabase.execSQL("drop Table if exists Products");
        MyDatabase.execSQL("drop Table if exists Cart");
        MyDatabase.execSQL("drop Table if exists Services");
        MyDatabase.execSQL("drop Table if exists Smart_Collar");
        onCreate(MyDatabase);

    }
//users
    public Boolean insert_Data(String email, String password) {

        SQLiteDatabase MyDatabase = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        String hashedPassword = hashPassword(password);

        contentValues.put("Email", email);
        contentValues.put("Password", hashedPassword);
        long result = MyDatabase.insert("All_users", null, contentValues);

        if (result == -1) {
            return false;
        } else {
            return true;
        }


    }

    public Boolean check_Email(String email) {
        SQLiteDatabase MyDatabase = this.getWritableDatabase();
        Cursor cursor = MyDatabase.rawQuery("Select * from All_users where Email = ?", new String[]{email});

        if (cursor.getCount() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public Boolean check_Email_Password(String email, String password) {
        SQLiteDatabase MyDatabase = this.getWritableDatabase();
        String hashedPassword = hashPassword(password);

        Cursor cursor = MyDatabase.rawQuery("Select * from All_users where Email = ? and Password = ?", new String[]{email, hashedPassword});

        if (cursor.getCount() > 0) {
            return true;
        } else {
            return false;
        }
    }
//products
    public long  addProduct(String name,double price){
        SQLiteDatabase dataB = this.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put("name",name);
        val.put("price",price);
        long id = dataB.insert("Products",null,val);
        dataB.close();
        return id;

    }
    public Cursor AlProducts(){
        SQLiteDatabase database = this.getReadableDatabase();
        return database.rawQuery("select * from Products",null);

    }

    //cart

    public long addToCart(String userEmail,int productId, int quantity) {
        SQLiteDatabase database = this.getWritableDatabase();

        long result;


        Cursor cursor = database.rawQuery(
                "SELECT id, quantity FROM Cart WHERE product_id = ? AND user_email = ?",
                new String[]{String.valueOf(productId), userEmail}
        );

        if (cursor.moveToFirst()) {
            int cartId = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            int currentQuantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));
            int newQuantity = currentQuantity + quantity;

            ContentValues values = new ContentValues();
            values.put("quantity", newQuantity);

            database.update("Cart", values, "id = ?", new String[]{String.valueOf(cartId)});
            result = cartId;
        } else {
            ContentValues values = new ContentValues();
            values.put("user_email", userEmail);
            values.put("product_id", productId);
            values.put("quantity", quantity);
            result = database.insert("Cart", null, values);
        }

        cursor.close();

        return result;
    }

    public Cursor cartItems(String userEmail){
        SQLiteDatabase database = this.getReadableDatabase();

        return database.rawQuery(
                "SELECT Cart.id, Cart.product_id, Products.name, Products.price, Cart.quantity " +
                        "FROM Cart INNER JOIN Products ON Cart.product_id = Products.id" + " WHERE Cart.user_email = ?", new String[]{userEmail});
    }

    public void insertInitialPro(){
        SQLiteDatabase dataB = this.getWritableDatabase();

        Cursor cursor = dataB.rawQuery("SELECT COUNT (*) FROM Products", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();

        if (count == 0){
            addProduct("Climbing Tower", 20.00);
            addProduct("House Cat Bed", 4.00);
            addProduct("Grain-free Chicken Food", 4.00);
            addProduct("Smart Collar", 50.00);
            addProduct("Care set", 2.00);
            addProduct("Hygiene Care Set", 7.00);
            addProduct("Hoodie", 1.00);
            addProduct("Winter Clothes", 1.30);
            addProduct("Toys With a Bell", 1.80);
            addProduct("Belt Jacket", 2.00);
        }
        dataB.close();
    }

    // remove
    public void removeFromCart(String userEmail,int cartId){
        SQLiteDatabase database = this.getWritableDatabase();
        database.delete("Cart","id=? AND user_email = ?",new String[]{String.valueOf(cartId), userEmail});
        database.close();
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public void insertInitialServices(){
        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM Services", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();

        if(count == 0){
            addServiceItem("Haircut service", 12.0);
            addServiceItem("Shower service", 10.0);
            addServiceItem("Nail cutting service", 8.0);
            addServiceItem("Ear and eye cleaning service", 8.0);
        }
        db.close();
    }

    private long addServiceItem(String name, double price){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("price", price);
        return db.insert("Services", null, values);
    }
}