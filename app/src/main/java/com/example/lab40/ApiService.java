package com.example.lab40;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public abstract class ApiService {
    @GET("posts")
    abstract // Endpoint
    Call<List<TextNote>> getTextNote();
}
