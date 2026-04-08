package com.example.dhms.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {
  @GetMapping
  public List<Map<String, String>> getDevices() {
    return List.of(Map.of("name","Lab-PC-01","status","Healthy"));
  }
}