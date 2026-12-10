package fr.fms.SpringStrockMvc.controller;


import fr.fms.SpringStrockMvc.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ArticleControler {

    private final ArticleService articleService;

    public ArticleControler(ArticleService articleService){
        this.articleService = articleService;
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }

}
