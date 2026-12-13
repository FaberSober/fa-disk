-- ------------------------- info -------------------------
-- @@ver: 1_000_007
-- @@info: 增加文件仓库配额和图标
-- ------------------------- info -------------------------
ALTER TABLE disk_store_bucket
    ADD COLUMN quota_bytes BIGINT NOT NULL DEFAULT 10737418240,
    ADD COLUMN icon VARCHAR(128) NULL;
