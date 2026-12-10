package fr.fms.SpringStrockMvc.service;

import fr.fms.SpringStrockMvc.entities.Article;
import java.util.Objects;

/**
 * Immutable result object representing the lookup outcome for an {@link Article} by name,
 * including whether it exists, whether it is currently active, and the entity itself if found.
 */
public class ArticleLookupResult {

    // Indicates whether an article with the searched name exists in persistence
    private final boolean exists;

    // Indicates whether the found article is active (false when not found or inactive)
    private final boolean active;

    // The matching Article entity, or null if no article was found
    private final Article article;

    /**
     * Constructs a new lookup result with explicit state values.
     *
     * @param exists  whether the article exists
     * @param active  whether the article is active
     * @param article the matching article entity, or {@code null} if not found
     */
    public ArticleLookupResult(boolean exists, boolean active, Article article) {
        this.exists = exists;
        this.active = active;
        this.article = article;
    }

    /**
     * Creates a lookup result representing an article that does not exist.
     *
     * @return a non-existent, inactive lookup result with a {@code null} article
     */
    public static ArticleLookupResult notFound() {
        return new ArticleLookupResult(false, false, null);
    }

    /**
     * Creates a lookup result from an existing {@link Article} entity.
     * Falls back to {@link #notFound()} if the provided article is {@code null}.
     *
     * @param article the found article entity
     * @return a lookup result reflecting the article's existence and active status
     */
    public static ArticleLookupResult found(Article article) {
        if (article == null) {
            return notFound();
        }
        return new ArticleLookupResult(true, article.isActive(), article);
    }

    /**
     * Returns whether an article was found.
     *
     * @return {@code true} if the article exists, {@code false} otherwise
     */
    public boolean isExists() {
        return exists;
    }

    /**
     * Returns whether the found article is active.
     *
     * @return {@code true} if the article exists and is active, {@code false} otherwise
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Returns the matched {@link Article} entity.
     *
     * @return the article entity, or {@code null} if not found
     */
    public Article getArticle() {
        return article;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        // Pattern matching for instanceof: safely casts to ArticleLookupResult if compatible
        if (!(o instanceof ArticleLookupResult that)) return false;
        return exists == that.exists
                && active == that.active
                && Objects.equals(article, that.article);
    }

    @Override
    public int hashCode() {
        // Computes hash code consistently with equals using all fields
        return Objects.hash(exists, active, article);
    }

    @Override
    public String toString() {
        // Provides a readable string representation for logging and debugging
        return "ArticleLookupResult{" +
                "exists=" + exists +
                ", active=" + active +
                ", article=" + article +
                '}';
    }
}
