package com.example.tea;

import com.google.gson.Gson;
import java.util.Map;

public class Tea {
    public static void main(String[] args) {
        System.out.println(new Gson().toJson(Map.of("mint", 3)));
    }
}
