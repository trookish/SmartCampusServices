package com.smartcampus.services;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class AnnouncementAdapter extends BaseAdapter {

    private Context context;
    private List<Announcement> announcements;

    public AnnouncementAdapter(Context context, List<Announcement> announcements) {
        this.context = context;
        this.announcements = announcements;
    }

    @Override
    public int getCount() {
        return announcements.size();
    }

    @Override
    public Object getItem(int position) {
        return announcements.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_announcement, parent, false);
        }

        Announcement announcement = announcements.get(position);

        TextView txtTitle = convertView.findViewById(R.id.txtAnnouncementTitle);
        TextView txtContent = convertView.findViewById(R.id.txtAnnouncementContent);
        TextView txtDate = convertView.findViewById(R.id.txtAnnouncementDate);

        txtTitle.setText(announcement.title);
        txtContent.setText(announcement.content);
        txtDate.setText(announcement.date);

        return convertView;
    }
}