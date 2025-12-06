package hfgsv.framework.base;

import java.util.List;

import lombok.Data;

@Data
public class FormBase {
	private String sessId;
	private String subSessId;
	private String eventId;
	private String windowId;
	private String windowName;
	private String message;
	private List<String> messageList;
}
