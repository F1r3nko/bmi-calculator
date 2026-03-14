package com.example.bmi_calculator;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Názov databázy a verzia
    private static final String DATABASE_NAME = "bmi_database.db";
    private static final int DATABASE_VERSION = 1;

    // Názov tabuľky a stĺpce
    private static final String TABLE_NAME     = "bmi_history";
    private static final String COL_ID         = "id";
    private static final String COL_NAME       = "name";
    private static final String COL_SURNAME    = "surname";
    private static final String COL_AGE        = "age";
    private static final String COL_WEIGHT     = "weight";
    private static final String COL_HEIGHT     = "height";
    private static final String COL_GENDER     = "gender";
    private static final String COL_BMI        = "bmi";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Vytvorenie tabuľky
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID      + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME    + " TEXT, " +
                COL_SURNAME + " TEXT, " +
                COL_AGE     + " INTEGER, " +
                COL_WEIGHT  + " REAL, " +
                COL_HEIGHT  + " INTEGER, " +
                COL_GENDER  + " TEXT, " +
                COL_BMI     + " REAL)";
        db.execSQL(createTable);
    }

    // Ak zmeníš verziu databázy – vymaže a vytvorí znova
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // ULOŽ záznam z Person objektu
    public boolean insertPerson(Person person) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME,    person.getName());
        values.put(COL_SURNAME, person.getSurname());
        values.put(COL_AGE,     person.getAge());
        values.put(COL_WEIGHT,  person.getWeight());
        values.put(COL_HEIGHT,  person.getHeight());
        values.put(COL_GENDER,  person.getGender());
        values.put(COL_BMI,     person.getBmi());

        long result = db.insert(TABLE_NAME, null, values);
        db.close();
        return result != -1; // true = úspech
    }

    // NAČÍTAJ všetky záznamy ako zoznam Person objektov
    public List<Person> getAllPersons() {
        List<Person> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                Person p = new Person(
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SURNAME))
                );
                p.setAge(cursor.getInt(cursor.getColumnIndexOrThrow(COL_AGE)));
                p.setWeight(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_WEIGHT)));
                p.setHeight(cursor.getInt(cursor.getColumnIndexOrThrow(COL_HEIGHT)));
                p.setGender(cursor.getString(cursor.getColumnIndexOrThrow(COL_GENDER)));
                p.setBmi(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_BMI)));
                list.add(p);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return list;
    }

    // VYMAŽ všetky záznamy
    public void deleteAll() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_NAME);
        db.close();
    }
}