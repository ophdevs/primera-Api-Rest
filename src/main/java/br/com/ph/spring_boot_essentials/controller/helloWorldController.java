package br.com.ph.spring_boot_essentials.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController //qual o tipo de controller estou criando
@RequestMapping("/v1/hello") // definir a rota
public class helloWorldController {

//    @GetMapping
//    public String helloWorld(){
//        return "hello world";
//    }

//    @GetMapping
//    public ResponseEntity<String> helloworld(){
//        return ResponseEntity.ok("hello world");
//    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public String get(){
        return "hello, world";
    }


}
