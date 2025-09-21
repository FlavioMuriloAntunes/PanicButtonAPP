package com.example.apptext1;


import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface PanicApiService {
    @POST("/api/panic")
    Call<String> triggerPanic(@Body PanicRequest request);
}
