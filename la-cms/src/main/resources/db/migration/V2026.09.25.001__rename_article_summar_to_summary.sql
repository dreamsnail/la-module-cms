-- cms_article.summar 是拼写错误，正确拼写是 summary。
--
-- 注意：这里新增一条迁移，而不是直接改 V2026.09.06.002 基线——已经应用过基线的环境
-- 会因为 Flyway 校验和变化而启动失败。已应用的迁移一律不修改，这是 Flyway 的基本约定。
ALTER TABLE `cms_article` RENAME COLUMN `summar` TO `summary`;
