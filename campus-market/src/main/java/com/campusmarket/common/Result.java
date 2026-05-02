package com.campusmarket.common;
import lombok.*;@Data @AllArgsConstructor @NoArgsConstructor
public class Result<T>{boolean success;String message;T data;
public static <T> Result<T> ok(T d){return new Result<>(true,"success",d);}
public static <T> Result<T> fail(String m){return new Result<>(false,m,null);}
}