package hfgsv.app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(classes = HFGSVApp.class) // 指定Web模块启动类
@TestPropertySource(locations = "classpath:application.yml") // 显式指定配置文件
@ComponentScan(basePackages = { "hfgsv.web", "hfgsv.db" }) // 扫描Web+DB模块
class HFGSVAppTests {

	@Test
	void contextLoads() {
	}

}
