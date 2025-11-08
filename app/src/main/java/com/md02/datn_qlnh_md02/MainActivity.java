package com.md02.datn_qlnh_md02;




import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.md02.datn_qlnh_md02.adapter.MenuAdapter;
import com.md02.datn_qlnh_md02.model.MenuItem;
import com.md02.datn_qlnh_md02.repository.MenuRepository; // Import MenuRepository

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MenuActivity";
    private RecyclerView recyclerView;
    private MenuAdapter menuAdapter;
    private ProgressBar progressBar;
    private MenuRepository menuRepository; // Khai báo Repository

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Khởi tạo Repository
        menuRepository = new MenuRepository();

        recyclerView = findViewById(R.id.recycler_menu);
        progressBar = findViewById(R.id.progress_bar_loading);

        // 1. Cấu hình RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Khởi tạo Adapter với danh sách rỗng (để tránh lỗi NullPointer)
        menuAdapter = new MenuAdapter(new ArrayList<>());
        recyclerView.setAdapter(menuAdapter);

        // 2. Gọi API để lấy dữ liệu thông qua Repository
        fetchMenuItems();
    }

    private void fetchMenuItems() {
        progressBar.setVisibility(View.VISIBLE); // Hiển thị loading

        // Gọi phương thức từ Repository, truyền vào Callback để xử lý kết quả
        menuRepository.getAllMenuItems(new MenuRepository.RepositoryCallback<List<MenuItem>>() {

            @Override
            public void onSuccess(List<MenuItem> items) {
                // Chạy trên luồng UI (vì onResponse của Retrofit đã được thực hiện trên luồng chính,
                // nhưng tốt nhất nên đảm bảo nếu Repository có xử lý bất đồng bộ khác)
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE); // Ẩn loading

                    // Cập nhật dữ liệu vào Adapter
                    menuAdapter.setMenuItems(items);
                    Log.d(TAG, "Lấy thành công " + items.size() + " món ăn.");
                });
            }

            @Override
            public void onError(String message) {
                // Xử lý lỗi (lỗi mạng, lỗi HTTP, lỗi logic server)
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE); // Ẩn loading
                    Toast.makeText(MainActivity.this, "Lỗi tải dữ liệu: " + message, Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Lỗi tải dữ liệu Menu: " + message);
                });
            }
        });
    }
}