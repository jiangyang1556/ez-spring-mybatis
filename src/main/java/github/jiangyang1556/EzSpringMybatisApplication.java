package github.jiangyang1556;

import github.jiangyang1556.ez.config.AppConfig;
import github.jiangyang1556.ez.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * @author jiangyang1556
 */
@SpringBootApplication
public class EzSpringMybatisApplication {

    public static void main(String[] args) {
        // 启动 Spring Boot 应用
        ConfigurableApplicationContext run = SpringApplication.run(AppConfig.class, args);
        UserService userService = (UserService) run.getBean("userService");
        userService.test();
    }
}
