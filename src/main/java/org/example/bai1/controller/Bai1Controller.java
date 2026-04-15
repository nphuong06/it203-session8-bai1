package org.example.bai1.controller;

import jakarta.validation.Valid;
import org.example.bai1.model.AddressDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class Bai1Controller {
    // Tại gây lại 500 vì không validation cho body dẫn đến khi spring map vào model có thể null hoặc lỗi mapping
    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {
        return ResponseEntity.ok("Update address successfully");
    }
}
