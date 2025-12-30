package com.example.lab6_sqlitedatabase;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class NoteActivity extends AppCompatActivity {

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
        setContentView(R.layout.activity_note);

        edtNote = findViewById(R.id.edtNote);
        btnSave = findViewById(R.id.btnSave);
        listView = findViewById(R.id.listView);

        db = new DatabaseHandler(this);
        loadData();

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

        // Giữ lâu để xoá
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            db.deleteNote(noteList.get(position).getId());
            loadData();
            return true;
        });
    }

    private void loadData() {
        noteList = db.getAllNotes();
        displayList = new ArrayList<>();

        for (Note n : noteList) {
            displayList.add(n.getContent());
        }

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayList
        );
        listView.setAdapter(adapter);
    }
}
