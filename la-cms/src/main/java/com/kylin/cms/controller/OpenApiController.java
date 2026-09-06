package com.kylin.cms.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kylin.cms.entity.*;
import com.kylin.cms.entity.Module;
import com.kylin.cms.service.*;
import com.kylin.common.core.annotation.JSONSerialized;
import com.kylin.common.core.beans.ResultBean;
import com.kylin.common.core.entity.Page;
import com.kylin.common.core.security.SecurityUtils;
import com.kylin.common.core.validator.Assert;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/app/cms")
public class OpenApiController {

    @Autowired
    private AdService adService;

    @Autowired
    private ModuleService moduleService;
    @Autowired
    private ArticleService articleService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private ExpertService expertService;
    @Autowired
    private ServiceDetailService serviceDetailService;
    @Autowired
    private FavoriteService favoriteService;
    @Autowired
    private TrendService trendService;

    @SaIgnore
    @GetMapping("/ad")
    public ResultBean<List<Ad>> getAdList(String position) {
        List<Ad> cacheList = adService.getCacheList();
        cacheList = cacheList.stream().filter(ad -> ad.getPosition().equals(position)).collect(Collectors.toList());
        return ResultBean.onSuccess(cacheList);
    }

    /**
     * 模块查询
     */
    @SaIgnore
    @GetMapping("/module/{position}")
    public ResultBean<List<Module>> getModuleList(@PathVariable String position) {
        List<Module> moduleList = moduleService.getModuleList();
        List<Module> newModuleList = moduleList.stream()
                .filter(module -> position.equals(module.getPosition()))
                .sorted(Comparator.comparing(Module::getShowSort, Comparator.nullsLast(Comparator.naturalOrder())))
                .collect(Collectors.toList());
        return ResultBean.onSuccess(newModuleList);
    }


    /**
     * 获取首页文章
     */
    @SaIgnore
    @GetMapping("/article/{parentId}/list/home")
    public ResultBean<List<Article>> getHotArticleList(@PathVariable  Long parentId) {
        List<Article> homeList = articleService.getHomeList(parentId);
        return ResultBean.onSuccess(homeList);
    }

    /**
     * 获取热门/精选文章
     */
    @SaIgnore
    @GetMapping("/article/{parentId}/list/hot")
    public ResultBean<Page<Article>> getArticleList(@PathVariable  Long parentId) {
        Page<Article> page = new Page<>();
        articleService.listPage(page, new QueryWrapper<Article>()
                .apply( " t1.category_id = t2.id ")
                .eq("t1.parent_id", parentId)
                .eq("t1.is_show", "Y")
                .eq("t1.is_hot", "Y")
                .orderByDesc("t1.show_sort")
                .orderByDesc("t1.create_time")
        );
        return ResultBean.onSuccess(page);
    }


    /**
     * 根据父类获取子分类列表（分类只支持2级）
     */
    @SaIgnore
    @GetMapping("/category/{parentId}")
    public ResultBean<List<Category>> getCategoryList(@PathVariable Long parentId) {
        List<Category> categoryList = categoryService.getCategoryList();
        List<Category> collect = categoryList.stream().filter(category -> parentId.equals(category.getParentId())).collect(Collectors.toList());
        return ResultBean.onSuccess(collect);
    }


    /**
     * 根据分类获取文章列表
     */
    @SaIgnore
    @GetMapping("/article/list")
    public ResultBean<Page<Article>> getArticleList(Long categoryId, Long parentId) {
        Page<Article> page = new Page<>();
        page = articleService.listPage(page, new QueryWrapper<Article>()
                .apply("t1.category_id = t2.id")
                .eq( categoryId != null,"t1.category_id", categoryId)
                .eq(parentId != null, "t1.parent_id", parentId)
                .eq("t1.is_show", "Y")
                .orderByDesc("t1.show_sort").orderByDesc("t1.create_time")
        );
        return ResultBean.onSuccess(page);
    }

    /**
     * 获取文章详情
     */
    @SaIgnore
    @GetMapping("/article")
    public ResultBean<Article> getArticleDetail(String id) {
        Article article = articleService.getById(id);
        return ResultBean.onSuccess(article);
    }

    /**
     * 获取首页推荐专家列表
     */
    @SaIgnore
    @GetMapping("/expert/list/home")
    public ResultBean<List<Expert>> getHomeExpertList() {
        List<Expert> homeList = expertService.getHomeExpertList();
        return ResultBean.onSuccess(homeList);
    }


    /**
     * 获取专家列表
     */
    @SaIgnore
    @GetMapping("/expert/list")
    public ResultBean<Page<Expert>> getExpertList(Long categoryId,String key) {
        Page<Expert> page = new Page<>();

        // 4.0：F7 —— category_ids 是逗号分隔的字符串（如 "1,2,13"），之前用 LIKE 子串匹配，
        // categoryId=1 会连带误命中 11/21/31 等。FIND_IN_SET 是精确的集合包含匹配，
        // apply() 走 PreparedStatement 参数绑定，不是拼接 SQL 字符串，不引入注入风险。
        page = expertService.listPage(page, new QueryWrapper<Expert>()
                .apply(!Objects.isNull(categoryId),"FIND_IN_SET({0}, category_ids)", categoryId)
                .and(StringUtils.isNotBlank( key), wrapper -> wrapper.like("name", key).or().like("fields", key))
                .eq("is_show", "1")
                .orderByDesc("show_sort")
                .orderByDesc("create_time")
        );
        return ResultBean.onSuccess(page);
    }


    /**
     * 获取专家详情
     */
    @SaIgnore
    @GetMapping("/expert/{expertId}")
    public ResultBean<Expert> getExpertDetail(@PathVariable Long expertId) {
        Expert expert = expertService.getById(expertId);
        return ResultBean.onSuccess(expert);
    }


    /**
     * 获取首页推荐服务详情列表
     */
    @SaIgnore
    @GetMapping("/serviceDetail/list/home")
    public ResultBean<List<ServiceDetail>> getHomeServiceDetailList() {
        List<ServiceDetail> homeList = serviceDetailService.getHomeServiceDetailList();
        return ResultBean.onSuccess(homeList);
    }


    /**
     * 获取服务详情列表
     */
    @SaIgnore
    @GetMapping("/serviceDetail/list")
    @JSONSerialized(clazz = ServiceDetail.class, includes = {"id", "name",  "themeColor", "icon"})
    public ResultBean<List<ServiceDetail>> getServiceDetailList() {
        List<ServiceDetail> serviceDetailList = serviceDetailService.getServiceDetailList();
        return ResultBean.onSuccess(serviceDetailList);
    }


    /**
     * 获取服务详情
     */
    @SaIgnore
    @GetMapping("/serviceDetail/{serviceDetailId}")
    public ResultBean<ServiceDetail> getServiceDetailDetail(@PathVariable Long serviceDetailId) {
        ServiceDetail serviceDetail = serviceDetailService.getById(serviceDetailId);
        return ResultBean.onSuccess(serviceDetail);
    }


    /**
     * 添加收藏
     *
     * @param targetId 目标ID
     * @param targetType 目标类型：article-文章，expert-专家
     */
    @PostMapping("/favorite/add")
    public ResultBean<Object> addFavorite(
            @RequestParam Long targetId,
            @RequestParam String targetType)
    {
        Assert.isBlank("目标ID不能为空", targetId);
        Assert.isBlank("目标类型不能为空", targetType);

        boolean success = favoriteService.addFavorite(SecurityUtils.getUserId(),targetId, targetType);
        if (success) {
            return ResultBean.onSuccess("收藏成功");
        } else {
            return ResultBean.onFail("已经收藏过了");
        }
    }

    /**
     * 取消收藏
     *
     * @param targetId 目标ID
     * @param targetType 目标类型：article-文章，expert-专家
     */
    @DeleteMapping("/favorite/remove")
    public ResultBean<Object> removeFavorite(
            @RequestParam Long targetId,
            @RequestParam String targetType)
    {
        Assert.isBlank("目标ID不能为空", targetId);
        Assert.isBlank("目标类型不能为空", targetType);

        boolean success = favoriteService.removeFavorite(SecurityUtils.getUserId(), targetId, targetType);
        if (success) {
            return ResultBean.onSuccess("取消收藏成功");
        } else {
            return ResultBean.onFail("取消收藏失败");
        }
    }

    /**
     * 检查是否已收藏
     *
     * @param targetId 目标ID
     * @param targetType 目标类型：article-文章，expert-专家
     */
    @GetMapping("/favorite/check")
    public ResultBean<Boolean> checkFavorite(
            @RequestParam Long targetId,
            @RequestParam String targetType)
    {
        Assert.isBlank("目标ID不能为空", targetId);
        Assert.isBlank("目标类型不能为空", targetType);

        boolean isFavorited = favoriteService.isFavorited(SecurityUtils.getUserId(), targetId, targetType);
        return ResultBean.onSuccess(isFavorited);
    }

    /**
     * 获取用户收藏列表（包含完整目标数据）
     *
     * @param targetType 目标类型：article-文章，expert-专家（可选）
     */
    @GetMapping("/favorite/list")
    public ResultBean<Page<Favorite>> getUserFavorites(
            @RequestParam(required = false) String targetType)
    {
        Page<Favorite> page = new Page<Favorite>();
        page = favoriteService.getUserFavoritesWithData(SecurityUtils.getUserId(), targetType, page);
        return ResultBean.onSuccess(page);
    }


    /**
     * 查询最新动态列表
     */
    @SaIgnore
    @GetMapping("/trends/latest")
    public ResultBean<List<Trend>> getLatestList(@RequestParam(defaultValue = "10") Integer limit)
    {
        List<Trend> trends = trendService.getLatestList(limit);
        return ResultBean.onSuccess(trends);
    }
}
