package github.jiangyang1556.ez.springmybatis.annotations;

import github.jiangyang1556.ez.springmybatis.register.EzImportBeanDefinitionRegistrar;
import org.springframework.context.annotation.Import;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author jiangyang1556
 * @description 注解用于扫描 mapper 的接口
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Import(EzImportBeanDefinitionRegistrar.class)
public @interface EzScan {
    String value() default "";
}
