package com.example.airproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "AirlineApp.db";
    private static final int DATABASE_VERSION = 2;

    private static final String TABLE_USERS = "users";
    private static final String COL_USERNAME = "username";
    private static final String COL_PASSWORD = "password";

    private static final String TABLE_TICKETS = "tickets";
    private static final String COL_TICKET_ID = "ticket_id";
    private static final String COL_PASSENGER_NAME = "passenger_name";
    private static final String COL_BOARD = "boardport";
    private static final String COL_DEBOARD = "deboardport";
    private static final String COL_NATION = "nation";
    private static final String COL_AGE = "age";
    private static final String COL_GENDER = "gender";
    private static final String COL_PASSPORT = "passport";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " ("
                + COL_USERNAME + " TEXT PRIMARY KEY, "
                + COL_PASSWORD + " TEXT)";

        String createTicketsTable = "CREATE TABLE " + TABLE_TICKETS + " ("
                + COL_TICKET_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_PASSENGER_NAME + " TEXT, "
                + COL_BOARD + " TEXT, "
                + COL_DEBOARD + " TEXT, "
                + COL_AGE + " INTEGER, "
                + COL_GENDER + " TEXT, "
                + COL_NATION + " TEXT, "
                + COL_PASSPORT + " TEXT)";


        db.execSQL(createUsersTable);
        db.execSQL(createTicketsTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TICKETS);
        onCreate(db);
    }

    public boolean insertUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME, username);
        values.put(COL_PASSWORD, password);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1; // returns true if inserted successfully
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS +
                        " WHERE " + COL_USERNAME + " = ? AND " + COL_PASSWORD + " = ?",
                new String[]{username, password});
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        db.close();
        return exists;
    }

    public long insertTicket(String passengerName,String boardport,String deboardport,String age,String gender,String nation,String passport) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PASSENGER_NAME, passengerName);
        values.put(COL_BOARD,boardport);
        values.put(COL_DEBOARD,deboardport);
        values.put(COL_AGE,age);
        values.put(COL_GENDER,gender);
        values.put(COL_NATION,nation);
        values.put(COL_PASSPORT,passport);

        long ticketId = db.insert(TABLE_TICKETS, null, values);
        db.close();
        return ticketId; // Will be -1 if failed
    }

    public Cursor getAllTickets() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_TICKETS, null);
    }

    public boolean deleteTicket(int ticketId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_TICKETS, COL_TICKET_ID + " = ?", new String[]{String.valueOf(ticketId)});
        return result > 0;
    }
}
