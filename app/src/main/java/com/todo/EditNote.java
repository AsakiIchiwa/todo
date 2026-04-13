package com.todo;

import android.content.Intent;
import android.os.Bundle;
import android.transition.TransitionManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditNote extends AppCompatActivity {
    EditText editTitle;
    EditText editDescription;
    Button btnSave;
    Button btnCancel;
    LinearLayout linearLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();

        linearLayout = findViewById(R.id.btn_holder);
        editDescription = findViewById(R.id.edit_edit_description);
        editTitle = findViewById(R.id.edit_edit_title);

        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnCancel.setVisibility(View.GONE);
                btnSave.setVisibility(View.GONE);
                TransitionManager.beginDelayedTransition(linearLayout);
                getOnBackPressedDispatcher();
            }
        });

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Note note = new Note(editDescription.getText().toString(), editTitle.getText().toString());
                note.setId(intent.getIntExtra("id", 1));
                if (new NoteHandler(EditNote.this).updateNote(note)) {
                    Toast.makeText(EditNote.this, "Note updated", Toast.LENGTH_SHORT).show();
                }else {
                    Toast.makeText(EditNote.this, "Failed updating", Toast.LENGTH_SHORT).show();
                }
                btnCancel.setVisibility(View.GONE);
                btnSave.setVisibility(View.GONE);
                TransitionManager.beginDelayedTransition(linearLayout);
                getOnBackPressedDispatcher();
            }
        });

        editDescription.setText(intent.getStringExtra("description"));
        editTitle.setText(intent.getStringExtra("title"));

    }
    public void OnBackPressedDispatcher() {
        btnCancel.setVisibility(View.GONE);
        btnSave.setVisibility(View.GONE);
        TransitionManager.beginDelayedTransition(linearLayout);
        super.getOnBackPressedDispatcher();
    }
}