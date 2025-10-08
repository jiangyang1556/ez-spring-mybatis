package github.jiangyang1556.ez.mapper;


import org.apache.ibatis.annotations.Select;

public interface OrderMapper {
    @Select("select count(1) from person")
    public int select();
}
