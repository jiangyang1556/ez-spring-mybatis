package github.jiangyang1556.ez.springmybatis.register;

import github.jiangyang1556.ez.springmybatis.annotations.EzScan;
import github.jiangyang1556.ez.springmybatis.scanner.EzScanner;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.type.AnnotationMetadata;
import org.springframework.core.type.classreading.MetadataReader;
import org.springframework.core.type.classreading.MetadataReaderFactory;
import org.springframework.core.type.filter.TypeFilter;

import java.io.IOException;
import java.util.Map;

/**
 * @ClassName EzBeanDefinitionRegister
 * @Description 使用扫描器扫描 mapper 接口并注册到 IOC 容器中交给 Spring 完成 Bean 后续的生命周期
 * @Author jiangyang1556
 * @Date 2025/10/8 19:56
 * @Version 1.0
 **/
public class EzImportBeanDefinitionRegistrar implements ImportBeanDefinitionRegistrar {
    @Override
    public void registerBeanDefinitions(AnnotationMetadata importingClassMetadata, BeanDefinitionRegistry registry) {
        Map<String, Object> annotationAttributes = importingClassMetadata.getAnnotationAttributes(EzScan.class.getName());
        String path = (String) annotationAttributes.get("value");
        EzScanner ezScanner = new EzScanner(registry);
        // TODO 后续需要学习这里为什么要这么做
        ezScanner.addIncludeFilter(new TypeFilter() {
            @Override
            public boolean match(MetadataReader metadataReader, MetadataReaderFactory metadataReaderFactory) throws IOException {
                return true;
            }
        });
        ezScanner.doScan(path);
    }
}
