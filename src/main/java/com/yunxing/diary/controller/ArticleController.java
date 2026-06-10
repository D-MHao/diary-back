package com.yunxing.diary.controller;


import com.yunxing.diary.entity.Article;
import com.yunxing.diary.service.ArticleService;
import com.yunxing.diary.utils.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;


    /*
    * 根据id获取文章
    *
    * @Param articleId 文章id
    * */
    @GetMapping("/{id}")
    public Response<Article> getArticle(@PathVariable int articleId){
        Article article = articleService.getArticleById(articleId);
        return Response.success(article);
    }


    /*
    * @Todo
    * */
    @GetMapping
    public Response<List<Article>> getArticleListByViewviewCount(){
        return Response.success(null);
    }
}
