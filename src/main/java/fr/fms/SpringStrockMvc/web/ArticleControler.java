package fr.fms.SpringStrockMvc.web;


import fr.fms.SpringStrockMvc.business.ArticleService;
import fr.fms.SpringStrockMvc.dao.ArticleRepository;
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
