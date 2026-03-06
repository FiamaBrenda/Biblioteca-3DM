package com.dm3.bliblioteca.Controller;

import com.dm3.bliblioteca.DTO.request.CarteirinhaRequestDTO;
import com.dm3.bliblioteca.DTO.request.UsuarioRequestDTO;
import com.dm3.bliblioteca.service.CarteirinhaService;
import com.dm3.bliblioteca.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("carteira")
public class CarteiraController {

    private final CarteirinhaService carteirinhaService;

    public CarteiraController(CarteirinhaService carteirinhaService) {
        this.carteirinhaService = carteirinhaService;
    }

    @PostMapping
    public ResponseEntity<?> criarCarteira(@RequestBody CarteirinhaRequestDTO dto){
        return ResponseEntity.ok(carteirinhaService.criarCarteira(dto));
    }

//    @GetMapping
//    public ResponseEntity<?> mostrarCarteira(@RequestBody Long id){
//        return ResponseEntity.ok(carteirinhaService. (id));
//    }
}
