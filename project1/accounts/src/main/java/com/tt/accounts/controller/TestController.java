package com.tt.accounts.controller;

import com.tt.accounts.dto.TestDto;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "api/test",produces = {MediaType.APPLICATION_JSON_VALUE})
public class TestController
{
    @PostMapping
    public ResponseEntity<Object> testMethod(@RequestBody TestDto testDto){
    return ResponseEntity.ok(testDto);

    }
}
