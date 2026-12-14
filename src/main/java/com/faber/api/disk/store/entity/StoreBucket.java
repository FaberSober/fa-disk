package com.faber.api.disk.store.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.faber.api.base.icon.FaIcon;
import com.faber.core.config.mybatis.handler.UniversalJsonTypeHandler;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.faber.core.annotation.FaModalName;
import com.faber.core.bean.BaseTnDelEntity;
import lombok.Data;

    
/**
 * STORE-库
 * 
 * @author Farando
 * @email faberxu@gmail.com
 * @date 2022-12-22 09:31:17
 */
@FaModalName(name = "STORE-库")
@TableName(value = "disk_store_bucket", autoResultMap = true)
@Data
public class StoreBucket extends BaseTnDelEntity {

    @ExcelProperty("ID")
    @TableId(type = IdType.AUTO)
    private Integer id;

    @ExcelProperty("库名称")
    private String name;

    @ExcelProperty("总文件大小")
    private Long size;

    @ExcelProperty("目录数量")
    private Long dirCount;

    @ExcelProperty("文件数量")
    private Long fileCount;

    private Long quotaBytes;

    private String icon;

    @TableField(typeHandler = UniversalJsonTypeHandler.class)
    private FaIcon iconConfig;

}
