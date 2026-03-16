package br.com.fiap.MatheusLion555764.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PratoController {

    @GetMapping("/pratos")
    public String listarPratos() {
        return "Pratos disponíveis: Pizza, Lasanha, Hamburguer";
    }

    @GetMapping("/pratos/destaque")
    public String pratoDestaque() {
        return "Prato destaque do dia: Pizza de Calabresa";
    }
}
