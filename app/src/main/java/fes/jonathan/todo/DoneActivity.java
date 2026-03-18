package fes.jonathan.todo;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import fes.jonathan.todo.adapter.TaskAdapter;
import fes.jonathan.todo.model.Task;
import fes.jonathan.todo.service.TaskService;

public class DoneActivity extends AppCompatActivity {

    private TaskService service;
    private boolean bound = false;
    private TaskAdapter adapter;

    private final ServiceConnection conn = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder binder) {
            service = ((TaskService.TaskBinder) binder).getService();
            bound = true;
            setupRecyclerView();
        }
        @Override
        public void onServiceDisconnected(ComponentName name) { bound = false; }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_done);

        bindService(new Intent(this, TaskService.class), conn, BIND_AUTO_CREATE);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        RecyclerView rv = findViewById(R.id.rv_done);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TaskAdapter(service.getCompleted(), new TaskAdapter.Listener() {
            @Override
            public void onCheck(Task task, boolean checked) {
                if (!checked) {
                    service.markPending(task);
                    adapter.refresh(service.getCompleted());
                }
            }
            @Override
            public void onDelete(Task task) {
                service.delete(task.getId());
                adapter.refresh(service.getCompleted());
            }
        });
        rv.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (bound) { unbindService(conn); bound = false; }
    }
}