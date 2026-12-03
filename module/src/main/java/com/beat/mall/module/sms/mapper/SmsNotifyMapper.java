package com.beat.mall.module.sms.mapper;


import com.beat.mall.common.entity.sms.SmsNotify;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface SmsNotifyMapper {

    @Select("SELECT * FROM sms_notify WHERE id = #{id} AND is_deleted = 0")
    SmsNotify getById(@Param("id") Long id);

    @Select("SELECT * FROM sms_notify WHERE id = #{id}")
    SmsNotify extractById(@Param("id") Long id);

    int update(SmsNotify entity);

    int insert(SmsNotify entity);

    @Update("UPDATE sms_notify SET is_deleted = 1, update_time = #{time} WHERE id = #{id}")
    int delete(@Param("id") Long id, @Param("time") int time);

    @Select("SELECT * FROM sms_notify WHERE is_deleted = 0")
    List<SmsNotify> getAll();

}