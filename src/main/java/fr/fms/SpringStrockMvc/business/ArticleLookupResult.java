package fr.fms.SpringStrockMvc.business;

import fr.fms.SpringStrockMvc.entities.Article;

public class ArticleLookupResult {
    private final boolean exists;
    private final boolean active;
    private final Article article;

    public ArticleLookupResult(final boolean exists, final boolean active, final Article article) {
        this.exists = exists;
        this.active = active;
        this.article = article;
    }
}
