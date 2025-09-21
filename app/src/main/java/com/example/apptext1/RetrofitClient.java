package com.example.apptext1;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    // Substitua pelo IP da máquina onde sua API Spring Boot está rodando
    // Se estiver usando emulador, use 10.0.2.2 para localhost do PC
    private static final String BASE_URL = "http://192.168.1.2:8080/";
    private static Retrofit retrofit = null;

    // Retorna a instância do service do Retrofit
    public static PanicApiService getInstance() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(PanicApiService.class);
    }
}
