package com.yunxing.diary.utils;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Response<T> {
    private int code;
    private T data;

    public static <T> Response<T> success(T data){
        return new Response<T>(200,data);
    }

    public static Response<String> error(){
        return new Response<String>(200,"");
    }
}
