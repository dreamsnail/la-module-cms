package com.kylin.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kylin.cms.common.enums.CmsRedisKeys;
import com.kylin.cms.entity.Trend;
import com.kylin.cms.mapper.TrendMapper;
import com.kylin.common.core.service.impl.DataServiceImpl;
import com.kylin.common.redis.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 系统动态信息业务层
 * 
 * @author wuhao
 * @version 1.0 - 2025-11-02
 */
@Service
public class TrendService extends DataServiceImpl<TrendMapper, Trend>
{

    @Autowired
    private RedisService redisService;

    /**
     * 根据动态类型查询动态列表
     * @param type 动态类型
     * @return 动态列表
     */
    public List<Trend> getByType(String type) {
        if (!StringUtils.hasText(type)) {
            return mapper.selectList(
                new QueryWrapper<Trend>()
                    .eq("status", "0")
                    .eq("is_show", "1")
                    .orderByDesc("show_sort", "create_time")
            );
        }
        return mapper.selectByType(type);
    }

    /**
     * 获取最新动态列表
     * @param limit 限制数量
     * @return 动态列表
     */
    public List<Trend> getLatestList(Integer limit) {
        String cacheKey = CmsRedisKeys.CMS_TREND_LIST.key();
        List<Trend> trendList = redisService.getCacheList(cacheKey);
        
        if (trendList.isEmpty()) {
            trendList = mapper.selectLatestList(limit);
            if (!trendList.isEmpty()) {
                redisService.setCacheList(cacheKey, trendList);
                // 设置缓存过期时间为30分钟
                redisService.expire(cacheKey, 30 * 60);
            }
        }
        
        return trendList;
    }

    /**
     * 创建系统动态
     * @param content 动态内容
     * @param type 动态类型
     * @param icon 图标
     * @param color 颜色
     * @return 是否成功
     */
    public boolean createTrend(String content, String type, String icon, String color) {
        Trend trend = new Trend();
        trend.setContent(content);
        trend.setType(type);
        trend.setIcon(icon);
        trend.setColor(color);
        trend.setIsShow("1");
        trend.setShowSort(0L);
        
        int result = save(trend);
        return result > 0;
    }

    /**
     * 创建用户注册动态
     * @param userName 用户名称
     * @return 是否成功
     */
    public boolean createRegisterTrend(String userName) {
        String content = userName + " 注册了会员";
        return createTrend(content, "register", "👋", "#4CAF50");
    }

    /**
     * 创建文章发布动态
     * @param userName 用户名称
     * @param articleTitle 文章标题
     * @return 是否成功
     */
    public boolean createArticleTrend(String userName, String articleTitle) {
        String content = userName + " 发布了文章《" + articleTitle + "》";
        return createTrend(content, "article", "📝", "#2196F3");
    }

    /**
     * 创建专家入驻动态
     * @param expertName 专家姓名
     * @return 是否成功
     */
    public boolean createExpertTrend(String expertName) {
        String content = "专家 " + expertName + " 入驻了平台";
        return createTrend(content, "expert", "👨‍🔬", "#FF9800");
    }

    /**
     * 创建服务发布动态
     * @param userName 用户名称
     * @param serviceName 服务名称
     * @return 是否成功
     */
    public boolean createServiceTrend(String userName, String serviceName) {
        String content = userName + " 发布了服务《" + serviceName + "》";
        return createTrend(content, "service", "🛠️", "#9C27B0");
    }

    /**
     * 创建系统通知动态
     * @param noticeContent 通知内容
     * @return 是否成功
     */
    public boolean createSystemTrend(String noticeContent) {
        return createTrend(noticeContent, "system", "📢", "#F44336");
    }

    @Override
    public void clearCache() {
        redisService.deleteObject(CmsRedisKeys.CMS_TREND_LIST.key());
    }

}
