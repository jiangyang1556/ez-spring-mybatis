package github.jiangyang1556.ez.springmybatis.scanner;

import github.jiangyang1556.ez.springmybatis.factoryBean.EzFactoryBean;
import org.springframework.beans.factory.annotation.AnnotatedBeanDefinition;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.context.annotation.ClassPathBeanDefinitionScanner;

import java.util.Set;

/**
 * @ClassName EzScanner
 * @Description 扫描器 自定义扫描规则扫描接口并修改接口BeanDefinition的BeanClassName以实现创建bean对象
 * @Author jiangyang1556
 * @Date 2025/10/8 20:00
 * @Version 1.0
 **/
public class EzScanner extends ClassPathBeanDefinitionScanner {
    public EzScanner(BeanDefinitionRegistry registry) {
        super(registry);
    }

    /**
     * 扫描接口
     * @param beanDefinition
     * @return
     */
    @Override
    protected boolean isCandidateComponent(AnnotatedBeanDefinition beanDefinition) {
        return beanDefinition.getMetadata().isInterface();
    }

    /**
     * @Description 修改接口类型 BeanDefinition 的实例化规则
     * @param basePackages
     */
    @Override
    public Set<BeanDefinitionHolder> doScan(String... basePackages) {

        Set<BeanDefinitionHolder> beanDefinitionHolders = super.doScan(basePackages);
        for (BeanDefinitionHolder beanDefinitionHolder : beanDefinitionHolders) {
            BeanDefinition beanDefinition = beanDefinitionHolder.getBeanDefinition();
            beanDefinition.getConstructorArgumentValues().addGenericArgumentValue(beanDefinition.getBeanClassName());
            // 由 EzFactoryBean 来创建 mapper Bean
            beanDefinition.setBeanClassName(EzFactoryBean.class.getName());
        }
        return beanDefinitionHolders;
    }
}
