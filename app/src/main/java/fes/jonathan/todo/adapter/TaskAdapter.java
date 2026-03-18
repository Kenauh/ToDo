package fes.jonathan.todo.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import fes.jonathan.todo.R;
import fes.jonathan.todo.model.Task;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    public interface Listener {
        void onCheck(Task task, boolean checked);
        void onDelete(Task task);
    }

    private List<Task> items;
    private final Listener listener;

    public TaskAdapter(List<Task> items, Listener listener) {
        this.items    = items;
        this.listener = listener;
    }

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Task t = items.get(pos);
        h.tvTitle.setText(t.getTitle());
        h.cbDone.setOnCheckedChangeListener(null);
        h.cbDone.setChecked(t.isCompleted());
        h.cbDone.setOnCheckedChangeListener((btn, checked) -> listener.onCheck(t, checked));
        h.btnDelete.setOnClickListener(v -> listener.onDelete(t));
    }

    @Override public int getItemCount() { return items.size(); }

    public void refresh(List<Task> newItems) {
        items = newItems;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CheckBox   cbDone;
        TextView   tvTitle;
        ImageButton btnDelete;

        ViewHolder(View v) {
            super(v);
            cbDone    = v.findViewById(R.id.cb_done);
            tvTitle   = v.findViewById(R.id.tv_title);
            btnDelete = v.findViewById(R.id.btn_delete);
        }
    }
}