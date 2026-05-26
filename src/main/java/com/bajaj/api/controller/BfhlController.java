package com.bajaj.api.controller;
import com.bajaj.api.dto.RequestDto;
import com.bajaj.api.dto.ResponseDto;
import com.bajaj.api.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
@CrossOrigin(origins = "*")
public class BfhlController {
    @Autowired private BfhlService bfhlService;

    @PostMapping
    public ResponseEntity<ResponseDto> process(@RequestBody(required = false) RequestDto request) {
        try {
            if (request == null || request.getData() == null) {
                ResponseDto err = new ResponseDto(); err.is_success = false; return ResponseEntity.ok(err);
            }
            return ResponseEntity.ok(bfhlService.processData(request));
        } catch (Exception e) {
            ResponseDto err = new ResponseDto(); err.is_success = false; return ResponseEntity.ok(err);
        }
    }
    
    @GetMapping
    public ResponseEntity<String> checkHealth() {
        return ResponseEntity.ok("API is Live. Send POST request to /bfhl");
    }
}
