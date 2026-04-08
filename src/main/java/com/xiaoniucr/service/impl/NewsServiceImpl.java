package com.xiaoniucr.service.impl;

import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.News;
import com.xiaoniucr.mapper.NewsMapper;
import com.xiaoniucr.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 文政策新闻实现类
 */
@Service
public class NewsServiceImpl implements NewsService {

    @Autowired
    private NewsMapper newsMapper;

    @Override
    public PageVo page(Map map) {
        List<News> list = newsMapper.findList(map);
        Integer total = newsMapper.findTotal(map);
        return new PageVo(total,list);
    }

    @Override
    public Integer save(News news) {
        Date date = new Date();
        news.setClickNum(0);
        news.setCreateTime(date);
        news.setUpdateTime(date);
        return newsMapper.insert(news);
    }

    @Override
    public Integer update(News news) {
        news.setUpdateTime(new Date());
        return newsMapper.updateByPrimaryKeySelective(news);
    }

    @Override
    public Integer del(Integer id) {
        return newsMapper.deleteByPrimaryKey(id);
    }

    @Override
    public News selectById(Integer id) {
        return newsMapper.selectByPrimaryKey(id);
    }

    @Override
    public List<News> findLatestList(Integer limit) {
        return newsMapper.findLatestList(limit);
    }

    @Override
    public List<News> findClickList(Integer limit) {
        return newsMapper.findClickList(limit);
    }

}
