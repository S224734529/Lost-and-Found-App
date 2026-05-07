package com.example.lostfoundapp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.*;
import android.widget.*;
import java.util.ArrayList;

public class AdvertAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Advert> advertList;

    public AdvertAdapter(Context context, ArrayList<Advert> advertList) {
        this.context = context;
        this.advertList = advertList;
    }

    @Override
    public int getCount() {
        return advertList.size();
    }

    @Override
    public Object getItem(int position) {
        return advertList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return advertList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_advert, parent, false);
        }

        ImageView imgAdvert = convertView.findViewById(R.id.imgAdvert);
        TextView txtTitle = convertView.findViewById(R.id.txtTitle);
        TextView txtCategory = convertView.findViewById(R.id.txtCategory);
        TextView txtCreatedAt = convertView.findViewById(R.id.txtCreatedAt);

        Advert advert = advertList.get(position);

        txtTitle.setText(advert.getPostType() + ": " + advert.getDescription());
        txtCategory.setText("Category: " + advert.getCategory());
        txtCreatedAt.setText("Posted: " + advert.getCreatedAt());

        // Use a try-catch to prevent crashes if image permissions are lost
        try {
            imgAdvert.setImageURI(Uri.parse(advert.getImageUri()));
        } catch (Exception e) {
            imgAdvert.setImageResource(android.R.drawable.ic_menu_report_image);
        }

        convertView.setOnClickListener(v -> {
            Intent intent = new Intent(context, AdvertDetailActivity.class);
            intent.putExtra("advert_id", advert.getId());
            context.startActivity(intent);
        });

        return convertView;
    }
}
