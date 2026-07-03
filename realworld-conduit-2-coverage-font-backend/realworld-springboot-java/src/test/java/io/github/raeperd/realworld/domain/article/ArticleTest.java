package io.github.raeperd.realworld.domain.article;

import io.github.raeperd.realworld.domain.article.comment.Comment;
import io.github.raeperd.realworld.domain.user.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ArticleTest {

    @Mock
    private ArticleContents contents;
    @Mock
    private ArticleTitle title;
    @Mock
    private User author;

    @Mock
    private User author2;

    @Mock
    private Comment comment;

    @Test
    void when_article_has_different_author_expect_not_equal_and_hashCode(@Mock User otherUser) {
        when(contents.getTitle()).thenReturn(title);

        var article = new Article(author, contents);
        var articleFromOtherUser = new Article(otherUser, contents);

        assertThat(articleFromOtherUser)
                .isNotEqualTo(article)
                .extracting(Article::hashCode)
                .isNotEqualTo(article.hashCode());
    }

    @Test
    void when_article_has_different_contents_expect_not_equal_and_hashCode(@Mock ArticleContents otherContents, @Mock ArticleTitle otherTitle) {
        when(contents.getTitle()).thenReturn(title);
        when(otherContents.getTitle()).thenReturn(otherTitle);

        var article = new Article(author, contents);
        var articleWithOtherContents = new Article(author, otherContents);

        assertThat(articleWithOtherContents)
                .isNotEqualTo(article)
                .extracting(Article::hashCode)
                .isNotEqualTo(article.hashCode());
    }

    @Test
    void when_article_has_same_author_and_title_expect_equal_and_hashCode() {
        when(contents.getTitle()).thenReturn(title);

        var article = new Article(author, contents);
        var articleWithSameAuthorSlug = new Article(author, contents);

        assertThat(articleWithSameAuthorSlug)
                .isEqualTo(article)
                .hasSameHashCodeAs(article);
    }

    @Test
    void when_article_has_not_same_author_should_throw_exception() {
        var article = new Article(author, contents);
        article.getComments().add(comment);

        when(comment.getId()).thenReturn(1L);

        Assertions.assertThrows(IllegalAccessError.class,
                () -> article.removeCommentByUser(author2, 1));
    }

    @Test
    void when_not_article_user_try_remove_comment_should_throw_exception() {
        var article = new Article(author, contents);
        article.getComments().add(comment);

        when(comment.getId()).thenReturn(1L);
        when(comment.getAuthor()).thenReturn(author2);

        Assertions.assertThrows(IllegalAccessError.class,
                () -> article.removeCommentByUser(author, 1));
    }
}