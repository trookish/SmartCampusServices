package com.smartcampus.services;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class AnnouncementsActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listViewAnnouncements;
    private EditText editTitle, editContent;
    private Button btnAddAnnouncement;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_announcements);

        dbHelper = new DatabaseHelper(this);
        listViewAnnouncements = findViewById(R.id.listViewAnnouncements);
        editTitle = findViewById(R.id.editAnnouncementTitle);
        editContent = findViewById(R.id.editAnnouncementContent);
        btnAddAnnouncement = findViewById(R.id.btnAddAnnouncement);

        loadAnnouncements();

        btnAddAnnouncement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = editTitle.getText().toString().trim();
                String content = editContent.getText().toString().trim();

                if (title.isEmpty() || content.isEmpty()) {
                    Toast.makeText(AnnouncementsActivity.this,
                            "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (dbHelper.addAnnouncement(title, content)) {
                    Toast.makeText(AnnouncementsActivity.this,
                            "Announcement added successfully", Toast.LENGTH_SHORT).show();
                    editTitle.setText("");
                    editContent.setText("");
                    loadAnnouncements();
                } else {
                    Toast.makeText(AnnouncementsActivity.this,
                            "Failed to add announcement", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void loadAnnouncements() {
        List<Announcement> announcements = dbHelper.getAllAnnouncements();
        AnnouncementAdapter adapter = new AnnouncementAdapter(this, announcements);
        listViewAnnouncements.setAdapter(adapter);
    }
}