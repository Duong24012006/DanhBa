package com.example.danhbadt;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    ContactAdapter adapter;
    List<Contact> contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        contactList = new ArrayList<>();
        contactList.add(new Contact("1.Nguyễn Văn A", "0123456789"));
        contactList.add(new Contact("2.Lê Văn B", "0987654321"));
        contactList.add(new Contact("3.Nguyễn Thị C", "0123456789"));
        contactList.add(new Contact("4.Trần Minh D", "04567876324"));
        contactList.add(new Contact("5.Nguyễn Quỳnh E", "0159264823"));
        contactList.add(new Contact("6.Nguyễn Ngọc F", "02863749"));
        contactList.add(new Contact("7.Đỗ Thanh T", "03524585"));
        contactList.add(new Contact("8.Nguyễn Huu K", "067647354"));
        contactList.add(new Contact("9.Trần Huỳnh H", "02749035"));
        contactList.add(new Contact("10.Lê Thị M", "076576541"));


        adapter = new ContactAdapter(this, contactList);
        recyclerView.setAdapter(adapter);
    }
}