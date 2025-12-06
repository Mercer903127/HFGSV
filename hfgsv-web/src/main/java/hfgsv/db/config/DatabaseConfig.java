package hfgsv.db.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

// 必须@Component交给Spring管理，或在@EnableConfigurationProperties中指定
@Component
@ConfigurationProperties(prefix = "spring.datasource")
public class DatabaseConfig {
	private String url;
	private String username;
	private String password;
	// Hikari子配置（内部类必须加getter/setter，或用@Data）
	private Hikari hikari;

	// ========== 必须加的getter/setter ==========
	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	// Hikari的getter/setter是关键！
	public Hikari getHikari() {
		return hikari;
	}

	public void setHikari(Hikari hikari) {
		this.hikari = hikari;
	}

	// 内部类Hikari也必须加getter/setter
	public static class Hikari {
		private int maximumPoolSize;
		private int minimumIdle;

		public int getMaximumPoolSize() {
			return maximumPoolSize;
		}

		public void setMaximumPoolSize(int maximumPoolSize) {
			this.maximumPoolSize = maximumPoolSize;
		}

		public int getMinimumIdle() {
			return minimumIdle;
		}

		public void setMinimumIdle(int minimumIdle) {
			this.minimumIdle = minimumIdle;
		}
	}
}