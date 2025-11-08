package com.informatika.todolistdesfika;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.informatika.todolistdesfika.network.ApiConfig;
import com.android.volley.DefaultRetryPolicy;

import java.util.HashMap;
import java.util.Map;

public class AddTodoActivity extends AppCompatActivity {
    EditText etTitle, etDesc;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_todo);

        etTitle = findViewById(R.id.etTitle);
        etDesc = findViewById(R.id.etDesc);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            if (title.isEmpty()) {
                etTitle.setError("Judul wajib diisi");
                return;
            }
            saveTodo();
        });
    }

    private void saveTodo() {
        StringRequest request = new StringRequest(Request.Method.POST, ApiConfig.ADD_TODO,
                response -> {
                    Toast.makeText(AddTodoActivity.this, "Todo ditambahkan!", Toast.LENGTH_SHORT).show();
                    finish();
                },
                error -> {
                    Toast.makeText(AddTodoActivity.this, "Gagal konek ke server: " + error.getMessage(), Toast.LENGTH_LONG).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("title", etTitle.getText().toString());
                params.put("description", etDesc.getText().toString());
                return params;
            }
        };

        request.setRetryPolicy(new DefaultRetryPolicy(
                10000, // timeout 10 detik
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        Volley.newRequestQueue(AddTodoActivity.this).add(request);
    }
}
