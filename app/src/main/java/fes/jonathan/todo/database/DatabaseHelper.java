package fes.jonathan.todo.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME       = "todo.db";
    public static final int    DB_VERSION    = 1;
    public static final String TABLE         = "tasks";
    public static final String COL_ID        = "id";
    public static final String COL_TITLE     = "title";
    public static final String COL_COMPLETED = "completed";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE " + TABLE + " (" +
                        COL_ID        + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_TITLE     + " TEXT NOT NULL, " +
                        COL_COMPLETED + " INTEGER DEFAULT 0)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int old, int nv) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }
}