package fes.jonathan.todo;

import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import fes.jonathan.todo.adapter.TaskAdapter;
import fes.jonathan.todo.model.Task;
import fes.jonathan.todo.service.TaskService;

public class MainActivity extends AppCompatActivity {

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
        setContentView(R.layout.activity_main);

        // Conectar al servicio
        bindService(new Intent(this, TaskService.class), conn, BIND_AUTO_CREATE);

        // Botón ir a Done
        findViewById(R.id.btn_go_done).setOnClickListener(v ->
                startActivity(new Intent(this, DoneActivity.class))
        );

        // FAB agregar tarea
        FloatingActionButton fab = findViewById(R.id.fab_add);
        fab.setOnClickListener(v -> showAddDialog());
    }

    private void setupRecyclerView() {
        RecyclerView rv = findViewById(R.id.rv_todo);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TaskAdapter(service.getPending(), new TaskAdapter.Listener() {
            @Override
            public void onCheck(Task task, boolean checked) {
                if (checked) {
                    service.markDone(task);
                    adapter.refresh(service.getPending());
                }
            }
            @Override
            public void onDelete(Task task) {
                service.delete(task.getId());
                adapter.refresh(service.getPending());
            }
        });
        rv.setAdapter(adapter);
    }

    private void showAddDialog() {
        EditText input = new EditText(this);
        input.setHint("Escribe tu tarea...");
        new AlertDialog.Builder(this)
                .setTitle("Nueva tarea")
                .setView(input)
                .setPositiveButton("Agregar", (d, w) -> {
                    String title = input.getText().toString().trim();
                    if (!title.isEmpty() && bound) {
                        service.addTask(title);
                        adapter.refresh(service.getPending());
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refrescar al regresar de DoneActivity
        if (bound && adapter != null)
            adapter.refresh(service.getPending());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (bound) { unbindService(conn); bound = false; }
    }
}