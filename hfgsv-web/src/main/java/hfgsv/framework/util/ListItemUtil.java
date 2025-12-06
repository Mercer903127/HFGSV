package hfgsv.framework.util;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Component;

@Component
public class ListItemUtil {
	public static ListItem convert(String value, String label) {
		return new ListItem(value, label);
	}

	/**
	 * 泛型列表转换为ListItem列表
	 * 
	 * @param dataList   源数据列表（任意实体类的List）
	 * @param valueField 作为ListItem.value的字段名（驼峰命名，与实体类字段一致）
	 * @param labelField 作为ListItem.label的字段名（驼峰命名，与实体类字段一致）
	 * @return List<ListItem> 转换后的列表
	 * @param <T> 泛型类型（任意实体类）
	 */
	public static <T> List<ListItem> convertList(List<T> dataList, String valueField, String labelField) {
		// 空列表直接返回空结果，避免NPE
		if (dataList == null || dataList.isEmpty()) {
			return new ArrayList<>();
		}

		List<ListItem> resultList = new ArrayList<>();
		for (T data : dataList) {
			if (data == null) {
				continue; // 跳过空对象
			}

			// 反射获取value字段值
			String value = getFieldValue(data, valueField);
			// 反射获取label字段值
			String label = getFieldValue(data, labelField);

			// 封装为ListItem（空值转空字符串，避免null）
			resultList.add(new ListItem(
					Objects.requireNonNullElse(value, ""),
					Objects.requireNonNullElse(label, "")));
		}
		return resultList;
	}

	public static <T> List<ListItem> convertListWithBlank(List<T> dataList, String valueField,
			String labelField) {
		List<ListItem> resultList = convertList(dataList, valueField, labelField);
		List<ListItem> listWithBlank = new ArrayList<>();
		listWithBlank.add(new ListItem("", "")); // 空白项
		listWithBlank.addAll(resultList);
		return listWithBlank;
	}

	/**
	 * 反射获取实体类的字段值（支持父类字段）
	 * 
	 * @param obj       目标对象
	 * @param fieldName 字段名（驼峰命名）
	 * @return 字段值（字符串类型，null则返回null）
	 */
	private static <T> String getFieldValue(T obj, String fieldName) {
		Class<?> clazz = obj.getClass();
		Field field = null;

		// 1. 先从当前类找字段，找不到则遍历父类
		while (clazz != null && field == null) {
			try {
				field = clazz.getDeclaredField(fieldName);
			} catch (NoSuchFieldException e) {
				clazz = clazz.getSuperclass(); // 找父类字段（比如EntityBase中的字段）
			}
		}

		// 字段不存在则抛出运行时异常（便于排查问题）
		if (field == null) {
			throw new RuntimeException("字段[" + fieldName + "]在类[" + obj.getClass().getName() + "]中不存在");
		}

		// 2. 私有字段设置可访问
		field.setAccessible(true);

		// 3. 获取字段值并转为字符串
		try {
			Object fieldValue = field.get(obj);
			return fieldValue == null ? null : fieldValue.toString();
		} catch (IllegalAccessException e) {
			throw new RuntimeException("获取字段[" + fieldName + "]值失败", e);
		}
	}
}
