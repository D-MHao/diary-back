DROP TABLE IF EXISTS `article_tag`;
DROP TABLE IF EXISTS `article`;


CREATE TABLE `article` (
                           `article_id` INT NOT NULL AUTO_INCREMENT COMMENT '文章ID，主键',
                           `title` VARCHAR(100) NOT NULL COMMENT '文章标题',
                           `create_date` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                           `update_date` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                           `category` VARCHAR(32) NOT NULL COMMENT '分类名称',
                           `excerpt` VARCHAR(300)  NOT NULL COMMENT '摘要，前300字符',
                           `content` LONGTEXT NOT NULL COMMENT '文章正文（Markdown 格式）',
                           `view_count` INT NOT NULL DEFAULT 0 COMMENT '阅读次数',
                           `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-草稿，1-已发布，2-回收站',
                           PRIMARY KEY (`article_id`),
                           INDEX `idx_create_date` (`create_date`),
                           INDEX `idx_category` (`category`),
                           FULLTEXT INDEX `idx_title_excerpt` (`title`, `excerpt`)  /* 可选：全文搜索 */
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='博客文章表';

CREATE TABLE `article_tag` (
                               `tag_id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY COMMENT '自增主键',
                               `article_id` INT NOT NULL COMMENT '文章ID',
                               `tag_name` VARCHAR(32) NOT NULL COMMENT '标签名称',
                               UNIQUE KEY `uk_article_tag` (`article_id`, `tag_name`),
                               CONSTRAINT `fk_article_tag_article` FOREIGN KEY (`article_id`)
                                   REFERENCES `article` (`article_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章-标签关联表';