package hfgsv.framework.manager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import hfgsv.db.entity.amg.AMGDepartment;

public class DepartmentManager {
	// 设为final：引用不可变，仅能修改集合内容
	private static final List<AMGDepartment> depList = new ArrayList<>();
	private static final List<AMGDepartment> depLevelList = new ArrayList<>();
	private static final Map<String, List<AMGDepartment>> deptSecMap = new ConcurrentHashMap<>();

	/**
	 * 初始化全量部门数据，同步更新部一级列表和课的Map
	 * 改造点：final集合不能重新赋值，改为「清空+添加元素」
	 */
	public static void init(List<AMGDepartment> inputDepList) {
		// 1. 清空原有数据（保留final引用，仅修改内容）
		depList.clear();
		// 2. 批量添加新数据（空值兜底，避免NPE）
		if (inputDepList != null && !inputDepList.isEmpty()) {
			depList.addAll(inputDepList);
		}
		// 3. 同步初始化部一级列表和课的Map
		initDepLevelList();
		initDeptSecMap();
	}

	/**
	 * 清空所有数据（保留final引用，仅清空内容）
	 */
	public static void clear() {
		depList.clear();
		depLevelList.clear();
		deptSecMap.clear();
	}

	/**
	 * 初始化部一级列表（final集合：清空+添加元素）
	 * 判定规则：secCode=000 且 grpCode=000
	 */
	public static void initDepLevelList() {
		// 1. 清空原有部一级数据
		depLevelList.clear();
		// 2. 空值兜底：depList为空则直接返回
		if (depList.isEmpty()) {
			return;
		}
		// 3. 过滤部一级数据并批量添加
		List<AMGDepartment> tmpList = depList.stream()
				.filter(dept -> "000".equals(dept.getSecCode())
						&& "000".equals(dept.getGrpCode()))
				.collect(Collectors.toList());
		depLevelList.addAll(tmpList); // 替换原「重新赋值」逻辑
	}

	/**
	 * 私有方法：构建「部depId-课列表」Map（逻辑不变）
	 */
	private static void initDeptSecMap() {
		deptSecMap.clear();
		if (depList.isEmpty() || depLevelList.isEmpty()) {
			return;
		}

		List<AMGDepartment> secLevelList = depList.stream()
				.filter(dept -> !"000".equals(dept.getSecCode())
						&& "000".equals(dept.getGrpCode()))
				.collect(Collectors.toList());

		for (AMGDepartment sec : secLevelList) {
			String targetDeptDepId = depLevelList.stream()
					.filter(dept -> dept.getHqBranchCode().equals(sec.getHqBranchCode())
							&& dept.getDepCode().equals(sec.getDepCode()))
					.map(AMGDepartment::getDepId)
					.findFirst()
					.orElse(null);

			if (targetDeptDepId == null) {
				continue;
			}

			deptSecMap.computeIfAbsent(targetDeptDepId, k -> new ArrayList<>())
					.add(sec);
		}

		deptSecMap.replaceAll((k, v) -> new ArrayList<>(v));
	}

	// ========== 新增：外部读取方法（返回不可修改视图，保护final集合） ==========
	/**
	 * 获取全量部门列表（返回不可修改视图，避免外部修改内部final集合）
	 */
	public static List<AMGDepartment> getDepList() {
		return Collections.unmodifiableList(depList);
	}

	/**
	 * 获取部一级列表（返回不可修改视图）
	 */
	public static List<AMGDepartment> getDepLevelList() {
		return Collections.unmodifiableList(depLevelList);
	}

	/**
	 * 获取部-课Map（返回不可修改视图）
	 */
	public static Map<String, List<AMGDepartment>> getDeptSecMap() {
		return Collections.unmodifiableMap(deptSecMap);
	}

	/**
	 * 根据部depId获取课列表（返回拷贝，避免外部修改Map内的列表）
	 */
	public static List<AMGDepartment> getSecListByDeptDepId(String deptDepId) {
		if (deptDepId == null || deptDepId.isBlank()) {
			return new ArrayList<>();
		}
		List<AMGDepartment> secList = deptSecMap.getOrDefault(deptDepId, new ArrayList<>());
		return new ArrayList<>(secList);
	}
}