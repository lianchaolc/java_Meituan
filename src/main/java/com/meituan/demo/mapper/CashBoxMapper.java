package com.meituan.demo.mapper;





import com.meituan.demo.bean.CashBox;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 款箱 Mapper
 * 学习点：
 * 1. 继承 BaseMapper<CashBox>，自动拥有增删改查、分页、条件查询方法
 * 2. @Mapper 交给 Spring 管理
 * 3. 不需要写任何 SQL 和 XML
 */
@Mapper
public interface CashBoxMapper {
    @Select("SELECT status, COUNT(*) AS cnt FROM cash_box WHERE deleted = 0 GROUP BY status")
    List<Map<String, Object>> countByStatus();

    @Select("<script>" +
            "SELECT * FROM cash_box WHERE deleted = 0 " +
            "<if test='status != null and status != \"\"'>AND status = #{status} </if>" +
            "<if test='customer != null and customer != \"\"'>AND customer = #{customer} </if>" +
            "ORDER BY update_time DESC" +
            "</script>")
    List<CashBox> search(@Param("status") String status, @Param("customer") String customer);

    @Insert("INSERT INTO cash_box (box_no, status, customer, amount, create_time, update_time, deleted) " +
            "VALUES (#{boxNo}, #{status}, #{customer}, #{amount}, #{createTime}, #{updateTime}, #{deleted})")
    int insert(CashBox cashBox);
    @Select("SELECT * FROM cash_box WHERE id = #{id} AND deleted = 0")
    CashBox getById(@Param("id") Long id);


}
