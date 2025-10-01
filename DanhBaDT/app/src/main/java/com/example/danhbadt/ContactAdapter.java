package com.example.danhbadt;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ViewHolder> {
    // Adapter này sẽ kết nối dữ liệu (List<Contact>) với RecyclerView
    private Context context; // dùng để truy cập tài nguyên, inflate layout
    private List<Contact> contactList;

    public ContactAdapter(Context context, List<Contact> contactList) {
        this.context = context;
        this.contactList = contactList;
    }

    @NonNull
    @Override
    public ContactAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Hàm này được gọi khi RecyclerView cần tạo 1 item mới
        // "Inflate" layout item_contact.xml thành View
        LayoutInflater inflater = LayoutInflater.from(context);
        View itemView = inflater.inflate(R.layout.item_contact, parent, false);

        // Tạo ViewHolder chứa các view trong item_contact
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactAdapter.ViewHolder holder, int position) {
        // Hàm này được gọi để gán dữ liệu cho item ở vị trí position
        Contact contact = contactList.get(position);

        // Gán dữ liệu vào ViewHolder
        holder.txtName.setText(contact.getName());
        holder.txtPhone.setText(contact.getPhone());
        holder.imgAvatar.setImageResource(R.mipmap.ic_launcher);
    }

    @Override
    public int getItemCount() {
        // Trả về tổng số phần tử trong danh sách
        return contactList.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        // ViewHolder: giữ tham chiếu tới các View trong layout item_contact.xml
        TextView txtName, txtPhone;
        ImageView imgAvatar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtPhone = itemView.findViewById(R.id.txtPhone);
            imgAvatar = itemView.findViewById(R.id.imgAvatar);
        }
    }

}
