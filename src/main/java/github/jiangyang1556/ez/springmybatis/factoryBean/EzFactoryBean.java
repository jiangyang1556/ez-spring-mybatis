package github.jiangyang1556.ez.springmybatis.factoryBean;

import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.Nullable;

/**
 * @ClassName EzFactoryBean
 * @Description 创建 mapper 接口 Bean 的工厂
 * @Author jiangyang1556
 * @Date 2025/10/8 20:02
 * @Version 1.0
 **/
public class EzFactoryBean implements FactoryBean {
    private Class mapperClass;

    public EzFactoryBean(Class mapperClass) {
        this.mapperClass = mapperClass;
    }

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    @Nullable
    @Override
    public Object getObject() throws Exception {
        if(!sqlSessionFactory.getConfiguration().hasMapper(mapperClass)) {
            sqlSessionFactory.getConfiguration().addMapper(mapperClass);
        }
        return sqlSessionFactory.openSession().getMapper(mapperClass);
    }

    @Nullable
    @Override
    public Class<?> getObjectType() {
        return mapperClass;
    }
}
