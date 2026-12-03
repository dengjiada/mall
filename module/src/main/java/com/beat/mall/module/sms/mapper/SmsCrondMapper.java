package com.beat.mall.module.sms.mapper;

import com.beat.mall.common.entity.sms.SmsCrond;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface SmsCrondMapper {

    @Select("SELECT * FROM sms_crond WHERE id = #{id} AND is_deleted = 0")
    SmsCrond getById(@Param("id") Long id);

    @Select("SELECT * FROM sms_crond WHERE id = #{id}")
    SmsCrond extractById(@Param("id") Long id);

    int update(SmsCrond entity);

    int insert(SmsCrond entity);

    @Update("UPDATE sms_crond SET is_deleted = 1, update_time = #{time} WHERE id = #{id}")
    int delete(@Param("id") Long id, @Param("time") int time);

    @Select("SELECT * FROM sms_crond WHERE is_deleted = 0")
    List<SmsCrond> getAll();

    @Select("select * from sms_crond where is_deleted = 0 and status = #{status} order by id asc limit 1")
    SmsCrond getByStatus(@Param("status") int status);
}