package com.yunxing.diary.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yunxing.diary.entity.Article;



public interface ArticleService extends IService<Article> {
    public Article getArticleById(int id);
}
