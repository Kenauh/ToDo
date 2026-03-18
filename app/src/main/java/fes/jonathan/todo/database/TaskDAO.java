package fes.jonathan.todo.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import fes.jonathan.todo.model.Task;

public class TaskDAO {
    private final DatabaseHelper helper;

    public TaskDAO(Context context) {
        helper = new DatabaseHelper(context);
    }

    public long insert(Task task) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(DatabaseHelper.COL_TITLE,     task.getTitle());
        v.put(DatabaseHelper.COL_COMPLETED, task.isCompleted() ? 1 : 0);
        long id = db.insert(DatabaseHelper.TABLE, null, v);
        db.close();
        return id;
    }

    public List<Task> getByStatus(boolean completed) {
        List<Task> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE, null,
                DatabaseHelper.COL_COMPLETED + "=?",
                new String[]{completed ? "1" : "0"},
                null, null, null);
        if (c.moveToFirst()) {
            do {
                list.add(new Task(
                        c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.COL_ID)),
                        c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_TITLE)),
                        c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.COL_COMPLETED)) == 1
                ));
            } while (c.moveToNext());
        }
        c.close(); db.close();
        return list;
    }

    public void update(Task task) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(DatabaseHelper.COL_TITLE,     task.getTitle());
        v.put(DatabaseHelper.COL_COMPLETED, task.isCompleted() ? 1 : 0);
        db.update(DatabaseHelper.TABLE, v,
                DatabaseHelper.COL_ID + "=?",
                new String[]{String.valueOf(task.getId())});
        db.close();
    }

    public void delete(int id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE,
                DatabaseHelper.COL_ID + "=?",
                new String[]{String.valueOf(id)});
        db.close();
    }
}