package hfgsv.framework.manager;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import hfgsv.db.entity.amz.AMZCode;

public class CodeManager {
	private static Map<String, List<AMZCode>> codeMap = new ConcurrentHashMap<>();

	public static void init(List<AMZCode> codeList) {
		// 1. 空值兜底：避免传入null导致流操作NPE
		if (codeList == null) {
			codeMap.clear();
			return;
		}

		// 2. 核心逻辑：按codeId分组（仅管理AMZCode，不转换ListItem）
		Map<String, List<AMZCode>> groupedMap = codeList.stream()
				// 外层：按codeId分组（key=codeId，value=对应AMZCode列表）
				.collect(Collectors.groupingBy(
						AMZCode::getCodeId,
						// 收集为ArrayList，保证有序性
						Collectors.toList()));

		// 3. 对每个分组内的AMZCode按valueSeq排序（保留原排序需求）
		groupedMap.forEach((codeId, codeListGroup) -> {
			codeListGroup.sort((c1, c2) -> {
				// 处理valueSeq为null的情况，避免NPE
				if (c1.getValueSeq() == null && c2.getValueSeq() == null)
					return 0;
				if (c1.getValueSeq() == null)
					return 1;
				if (c2.getValueSeq() == null)
					return -1;
				return c1.getValueSeq().compareTo(c2.getValueSeq());
			});
		});

		// 4. 线程安全赋值：先清空原有数据，再批量放入新分组（保持ConcurrentHashMap实例）
		codeMap.clear();
		codeMap.putAll(groupedMap);
	}

	public static void clear() {
		codeMap.clear();
	}
}
