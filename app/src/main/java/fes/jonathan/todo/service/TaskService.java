package fes.jonathan.todo.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import java.util.List;
import fes.jonathan.todo.database.TaskDAO;
import fes.jonathan.todo.model.Task;

public class TaskService extends Service {

    private final IBinder binder = new TaskBinder();
    private TaskDAO dao;

    public class TaskBinder extends Binder {
        public TaskService getService() { return TaskService.this; }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        dao = new TaskDAO(this);
    }

    @Override
    public IBinder onBind(Intent intent) { return binder; }

    public long  addTask(String title)        { return dao.insert(new Task(title)); }
    public List<Task> getPending()            { return dao.getByStatus(false); }
    public List<Task> getCompleted()          { return dao.getByStatus(true); }
    public void markDone(Task t)   { t.setCompleted(true);  dao.update(t); }
    public void markPending(Task t){ t.setCompleted(false); dao.update(t); }
    public void delete(int id)     { dao.delete(id); }
}