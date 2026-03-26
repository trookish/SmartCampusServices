package com.smartcampus.services;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {

    private EditText editName, editEmail, editMessage;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        editName = findViewById(R.id.editContactName);
        editEmail = findViewById(R.id.editContactEmail);
        editMessage = findViewById(R.id.editContactMessage);
        btnSubmit = findViewById(R.id.btnSubmitContact);

        TextView txtDeveloper = findViewById(R.id.txtDeveloperInfo);
        txtDeveloper.setText("Developed by NexaCampus Innovations\n\nConnect with us:");

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editName.getText().toString().trim();
                String email = editEmail.getText().toString().trim();
                String message = editMessage.getText().toString().trim();

                if (name.isEmpty() || email.isEmpty() || message.isEmpty()) {
                    Toast.makeText(ContactActivity.this,
                            "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                Toast.makeText(ContactActivity.this,
                        "Thank you for contacting us!", Toast.LENGTH_LONG).show();
                editName.setText("");
                editEmail.setText("");
                editMessage.setText("");
            }
        });
    }
}