package github.jiangyang1556.ez.config;

import github.jiangyang1556.ez.springmybatis.annotations.EzScan;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import java.io.IOException;

/**
 * @ClassName AppConfig
 * @Description 服务器端配置类
 * @Author jiangyang1556
 * @Date 2025/10/8 19:54
 * @Version 1.0
 **/
@ComponentScan("github.jiangyang1556.ez")
@EzScan("github.jiangyang1556.ez.mapper")
public class AppConfig {
    @Bean
    public SqlSessionFactory sqlSessionFactory() throws IOException {
        return new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("mybatis-config.xml"));
    }
}
