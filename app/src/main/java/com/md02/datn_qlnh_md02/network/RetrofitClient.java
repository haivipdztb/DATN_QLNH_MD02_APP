package com.md02.datn_qlnh_md02.network;

// File: com/md02/datn_qlnh_md02/network/RetrofitClient.java





import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    // **THAY THẾ ĐỊA CHỈ NÀY BẰNG BASE URL THỰC TẾ CỦA BẠN**
    private static final String BASE_URL = "http://192.168.1.84:3000/";

    private static RetrofitClient instance = null;
    private final ApiService apiService;

    private RetrofitClient() {
        // 1. Cấu hình Logging Interceptor để xem request/response trong Logcat
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        // 2. Tạo OkHttpClient và thêm Interceptor
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(logging)
                .build();

        // 3. Khởi tạo Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .client(client) // Gán OkHttpClient đã cấu hình
                .build();

        // 4. Tạo đối tượng Service
        apiService = retrofit.create(ApiService.class);
    }

    /**
     * Phương thức để lấy instance duy nhất của RetrofitClient (Singleton)
     */
    public static synchronized RetrofitClient getInstance() {
        if (instance == null) {
            instance = new RetrofitClient();
        }
        return instance;
    }

    /**
     * Phương thức để lấy đối tượng ApiService
     */
    public ApiService getApiService() {
        return apiService;
    }
}