package com.informatika.todolistdesfika;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.informatika.todolistdesfika.model.Todo;
import com.informatika.todolistdesfika.network.ApiConfig;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    Button btnAdd;
    List<Todo> todoList = new ArrayList<>();
    TodoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);

        // ❌ Salah: tanda kurung tidak ditutup
        recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));
        adapter = new TodoAdapter(todoList);
        recyclerView.setAdapter(adapter);

        // ❌ Salah: tanda kurung penutup lambda kurang
        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddTodoActivity.class))
        );

        loadTodos();
    }

    private void loadTodos() {
        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                ApiConfig.GET_TODOS,
                null,
                response -> {
                    try {
                        if (response.optString("status").equals("success")) {
                            JSONArray arr = response.getJSONArray("data");
                            todoList.clear();
                            for (int i = 0; i < arr.length(); i++) {
                                JSONObject obj = arr.getJSONObject(i);
                                Todo t = new Todo();
                                t.setId(obj.optInt("id"));
                                t.setTitle(obj.optString("title"));
                                t.setDescription(obj.optString("description"));
                                t.setIs_done(obj.optInt("is_done"));
                                todoList.add(t);
                            }
                            adapter.notifyDataSetChanged();
                        } else {
                            Toast.makeText(MainActivity.this, "Response error", Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        Toast.makeText(MainActivity.this, "Parse error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                },
                error -> Toast.makeText(MainActivity.this, "Gagal konek server", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(MainActivity.this).add(request);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTodos();
    }
}
