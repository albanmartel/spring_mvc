package fr.fms.SpringStrockMvc.controller;


import fr.fms.SpringStrockMvc.entities.Article;
import fr.fms.SpringStrockMvc.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ArticleControler {

    private final ArticleService articleService;

    public ArticleControler(ArticleService articleService){
        this.articleService = articleService;
    }

    @GetMapping("/index")
    public String index(Model model) {
        List<Article> articles = articleService.getAllActiveArticles();
        model.addAttribute("articles", articles);
        return "articles";
    }

}
