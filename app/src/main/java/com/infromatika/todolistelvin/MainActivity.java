package com.infromatika.todolistelvin;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements TaskAdapter.OnTaskClickListener {
    private List<Task> taskList = new ArrayList<>();
    private TaskAdapter adapter;
    private EditText taskInput;
    private Button addButton;
    private RecyclerView recyclerView;  // Pastikan variabel ini dideklarasikan

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        taskInput = findViewById(R.id.task_input);
        addButton = findViewById(R.id.add_button);
        recyclerView = findViewById(R.id.recycler_view);  // Pastikan inisialisasi ini benar

        adapter = new TaskAdapter(taskList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));
        // Jika error di sini, coba ganti 'this' dengan 'MainActivity.this'
        recyclerView.setAdapter(adapter);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String taskName = taskInput.getText().toString().trim();
                if (!taskName.isEmpty()) {
                    taskList.add(new Task(taskName));
                    adapter.notifyDataSetChanged();
                    taskInput.setText("");
                }
            }
        });
    }

    private MainActivity getMainActivity() {
        return MainActivity.this;
    }

    @Override
    public void onTaskToggle(int position) {
        Task task = taskList.get(position);
        task.setCompleted(!task.isCompleted());
        adapter.notifyItemChanged(position);
    }

    @Override
    public void onTaskDelete(int position) {
        taskList.remove(position);
        adapter.notifyItemRemoved(position);
    }
}