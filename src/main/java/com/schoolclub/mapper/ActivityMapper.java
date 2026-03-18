package com.schoolclub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.schoolclub.entity.Activity;
import com.schoolclub.dto.ActivityDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ActivityMapper extends BaseMapper<Activity> {
    
    @Select("SELECT a.*, c.name as clubName FROM activity a LEFT JOIN club c ON a.club_id = c.id WHERE a.id = #{id}")
    ActivityDTO selectActivityDetail(@Param("id") Long id);

    @Select("SELECT c.name as clubName, COUNT(a.id) as activityCount FROM club c LEFT JOIN activity a ON c.id = a.club_id GROUP BY c.id, c.name")
    java.util.List<java.util.Map<String, Object>> selectClubActivityStats();
}
