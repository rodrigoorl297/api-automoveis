package com.mycompany.automoveis.controller;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import com.mycompany.automoveis.model.Automovel;

@RestController
@RequestMapping("/automoveis")
public class AutomovelController {

    private List<Automovel> lista = new ArrayList<>();

    @GetMapping
    public List<Automovel> listar() {
        return lista;
    }

    @GetMapping("/{id}")
    public Automovel consultar(@PathVariable Long id) {
        for (Automovel a : lista) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }

    @PostMapping
    public Automovel incluir(@RequestBody Automovel automovel) {
        lista.add(automovel);
        return automovel;
    }
}
