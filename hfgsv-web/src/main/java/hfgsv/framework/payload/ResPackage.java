package hfgsv.framework.payload;

import lombok.Data;

@Data
public class ResPackage<T> {
	private int code;       // 响应码（200成功，500失败）
	private String message; // 响应信息
	private T data;         // 响应数据

	// 构造器私有化，用静态方法创建
	private ResPackage(int code, String message, T data) {
		this.code = code;
		this.message = message;
		this.data = data;
	}

	// 成功响应（带数据）
	public static <T> ResPackage<T> success(T data) {
		return new ResPackage<>(200, "操作成功", data);
	}

	// 成功响应（无数据）
	public static <T> ResPackage<T> success() {
		return success(null);
	}

	// 失败响应
	public static <T> ResPackage<T> error(String message) {
		return new ResPackage<>(500, message, null);
	}
}
