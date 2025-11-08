package com.md02.datn_qlnh_md02.adapter;



import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.md02.datn_qlnh_md02.R; // Thay thế bằng package thực tế của bạn
import com.md02.datn_qlnh_md02.model.MenuItem;
import java.util.List;
import java.text.DecimalFormat;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.MenuViewHolder> {

    private List<MenuItem> menuItems;

    public MenuAdapter(List<MenuItem> menuItems) {
        this.menuItems = menuItems;
    }

    // Phương thức giúp cập nhật dữ liệu mới sau khi gọi API
    public void setMenuItems(List<MenuItem> newItems) {
        this.menuItems = newItems;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_menu, parent, false);
        return new MenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        MenuItem item = menuItems.get(position);

        // Sử dụng DecimalFormat để định dạng giá cho dễ đọc
        DecimalFormat formatter = new DecimalFormat("#,### VNĐ");

        holder.tvName.setText(item.getName());
        holder.tvPrice.setText("Giá: " + formatter.format(item.getPrice()));
        holder.tvCategory.setText("Danh mục: " + item.getCategory());
        // TODO: Xử lý hiển thị ảnh món ăn nếu có trường ảnh
    }

    @Override
    public int getItemCount() {
        return menuItems.size();
    }

    // ViewHolder: Giữ các view để tái sử dụng
    public static class MenuViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPrice, tvCategory;

        public MenuViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_menu_item_name);
            tvPrice = itemView.findViewById(R.id.tv_menu_item_price);
            tvCategory = itemView.findViewById(R.id.tv_menu_item_category);
        }
    }
}
