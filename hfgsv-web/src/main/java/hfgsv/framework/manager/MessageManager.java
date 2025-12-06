package hfgsv.framework.manager;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import hfgsv.db.entity.amz.AMZMessage;

public class MessageManager {
	private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{(\\d+)\\}");

	private static Map<String, AMZMessage> msgMap = new ConcurrentHashMap<>();

	public static void init(List<AMZMessage> msgList) {
		if (msgList == null || msgList.isEmpty()) {
			return;
		}

		for (AMZMessage msg : msgList) {
			if (msg == null || msg.getMessageId() == null || msg.getMessageId().isBlank()) {
				continue;
			}
			msgMap.put(msg.getMessageId().trim(), msg);
		}
	}

	public static void clear() {
		msgMap.clear();
	}

	public static String getMessage(String messageId) {
		return msgMap.get(messageId).getMessage();
	}

	public static String getMessage(String messageId, Object... args) {
		String originalMsg = msgMap.get(messageId.trim()).getMessage();
		Matcher matcher = PLACEHOLDER_PATTERN.matcher(originalMsg);

		StringBuilder sb = new StringBuilder();
		while (matcher.find()) {
			// 获取占位符中的数字（如{1}→1）
			int index = Integer.parseInt(matcher.group(1));
			// 匹配参数（index-1对应args的索引，参数不足则保留原占位符）
			String replacement = (index - 1 < args.length && index - 1 >= 0)
					? (args[index - 1] == null ? "" : args[index - 1].toString())
					: matcher.group(); // 参数不足，保留原占位符
			// 替换并追加到结果
			matcher.appendReplacement(sb, Matcher.quoteReplacement(replacement));
		}
		// 追加剩余未匹配的部分
		matcher.appendTail(sb);
		
		return sb.toString();
	}
}
