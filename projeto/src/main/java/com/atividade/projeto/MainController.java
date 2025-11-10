package com.atividade.projeto;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/elenco")
    public String elenco() {
        return "elenco";
    }

    @GetMapping("/titulos")
    public String titulos() {
        return "titulos";
    }

    @GetMapping("/calendario")
    public String calendario() {
        return "calendario";
    }
}
