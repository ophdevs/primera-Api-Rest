package br.com.ph.spring_boot_essentials.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.OK)
    public String get1(@PathVariable("id") String id)
    {
        return "hello, world " + id;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public String get2(@RequestParam(value = "name", required = true )  String name){ //por padrao o required é obrigatorio passar o parametro
        return "hello world " + name;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public String post1(){
        return "hello, world";
    }




}
