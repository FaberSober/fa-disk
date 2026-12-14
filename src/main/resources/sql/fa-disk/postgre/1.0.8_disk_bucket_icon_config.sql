-- ------------------------- info -------------------------
-- @@ver: 1_000_008
-- @@info: 增加文件仓库图标配置
-- ------------------------- info -------------------------
ALTER TABLE disk_store_bucket ADD COLUMN IF NOT EXISTS icon_config jsonb;
