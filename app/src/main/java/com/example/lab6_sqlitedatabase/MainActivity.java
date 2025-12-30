package com.example.lab6_sqlitedatabase;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtNote;
    Button btnSave;
    ListView listView;

    DatabaseHandler db;
    ArrayList<Note> noteList;
    ArrayList<String> displayList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Edge to edge
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Áp dụng padding cho EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ view
        edtNote = findViewById(R.id.edtNote);
        btnSave = findViewById(R.id.btnSave);
        listView = findViewById(R.id.listView);

        db = new DatabaseHandler(this);

        loadData();

        // Lưu ghi chú
        btnSave.setOnClickListener(v -> {
            String content = edtNote.getText().toString().trim();
            if (content.isEmpty()) {
                Toast.makeText(this, "Nhập ghi chú!", Toast.LENGTH_SHORT).show();
            } else {
                db.addNote(content);
                edtNote.setText("");
                loadData();
            }
        });

        // Xóa ghi chú khi giữ lâu
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            db.deleteNote(noteList.get(position).getId());
            loadData();
            return true;
        });
    }

    // Load dữ liệu từ database
    private void loadData() {
        noteList = db.getAllNotes();
        displayList = new ArrayList<>();
        for (Note n : noteList) {
            displayList.add(n.getContent());
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        listView.setAdapter(adapter);
    }
}
