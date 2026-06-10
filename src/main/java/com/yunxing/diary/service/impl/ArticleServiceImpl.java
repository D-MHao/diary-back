package com.yunxing.diary.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yunxing.diary.entity.Article;
import com.yunxing.diary.mapper.ArticleMapper;
import com.yunxing.diary.mapper.TagMapper;
import com.yunxing.diary.service.ArticleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {
    @Resource
    ArticleMapper articleMapper;
    @Resource
    TagMapper tagMapper;

    public Article getArticleById(int id){
        LambdaQueryWrapper<Article> queryWrapper = new LambdaQueryWrapper<>();
        Article article = articleMapper.selectById(id);
        List<String> tags = tagMapper.getTagByArticleId(id);
        article.setTags(tags);
        return article;
    }
}
