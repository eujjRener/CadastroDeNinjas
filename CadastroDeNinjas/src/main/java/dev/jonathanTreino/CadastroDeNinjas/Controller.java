package dev.jonathanTreino.CadastroDeNinjas;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // para controller
@RequestMapping // para mapeear as rotas da url
public class Controller {

    @GetMapping("/boasVindas") //pegar as informações - ler a mensagem
    public String boasVindas(){
        return "Essa é a minha primeira mensagem nessa rota";
    }

}
