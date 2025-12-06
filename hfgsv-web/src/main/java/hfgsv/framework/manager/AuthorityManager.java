package hfgsv.framework.manager;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import hfgsv.db.entity.amz.AMZAuthority;

public class AuthorityManager {
	private static Map<String, List<String>> authMap = new ConcurrentHashMap<>();

	public static void init(List<AMZAuthority> authorityList) {

		// 2. 按athId分组，收集eventId列表（核心逻辑）
		Map<String, List<String>> groupedMap = authorityList.stream()
				.collect(Collectors.groupingBy(
						AMZAuthority::getAthId, // 分组key：athId
						Collectors.mapping(AMZAuthority::getEventId, Collectors.toList()) // 分组value：eventId列表
				));
		authMap = groupedMap;
	}

	public static void clear() {
		authMap.clear();
	}

	public static boolean isAuthorized(String athId, String eventId) {
		List<String> eventIds = authMap.get(athId);

		return eventIds != null && eventIds.contains(eventId);
	}

}
