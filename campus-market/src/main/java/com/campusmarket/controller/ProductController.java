package com.campusmarket.controller;
import org.springframework.web.bind.annotation.*;import java.util.*;import com.campusmarket.common.Result;
@RestController @RequestMapping("/api/products")
public class ProductController{
@GetMapping public Result<?> list(){return Result.ok(List.of(Map.of("id",1,"title","Used Laptop","price",1999)));}
@PostMapping public Result<?> create(@RequestBody Map<String,Object> body){return Result.ok(body);}
}