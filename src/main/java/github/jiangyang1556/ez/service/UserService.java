package github.jiangyang1556.ez.service;

import github.jiangyang1556.ez.mapper.OrderMapper;
import github.jiangyang1556.ez.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @ClassName UserService
 * @Description userService
 * @Author jiangyang1556
 * @Date 2025/10/8 20:11
 * @Version 1.0
 **/
@Component
public class UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private OrderMapper orderMapper;

    public void test() {
        System.out.println(userMapper.select());
        System.out.println(orderMapper.select());
    }
}
