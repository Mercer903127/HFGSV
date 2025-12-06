package hfgsv.db.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan(
    value = "hfgsv.db.mapper", 
    sqlSessionFactoryRef = "sqlSessionFactory" // 关联自动配置的SqlSessionFactory
)
@EnableConfigurationProperties // 启用配置绑定
public class DatabaseAutoConfig {
	// 无需手动定义数据源，Spring Boot会自动根据application.yml创建HikariDataSource
	public DatabaseAutoConfig() {
		System.out.println("✅ DatabaseAutoConfig 构造函数执行");
	}
}