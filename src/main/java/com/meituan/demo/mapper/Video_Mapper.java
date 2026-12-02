package com.meituan.demo.mapper;

import com.meituan.demo.bean.User;
import com.meituan.demo.bean.VideoInfoEntity;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

@Repository
public interface Video_Mapper {
    @Select("select * from video_info  where videono=#{videono}")
    VideoInfoEntity findByUsernametest(@Param("videono") String VideoId);//  查询所有



}
