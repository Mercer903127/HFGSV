// src/routes/(AMZ)/AMZ03S02/+page.server.ts
import { ApiService } from "$lib/services/apiService";
import type { ResPackage, ReqPackage } from "$lib/types/api/payload";
import type { AMZ03S02Form } from "$lib/types/form/AMZ/AMZForms";
import type { LoadEvent, Actions } from "@sveltejs/kit";

// 后端接口常量
const API_ENDPOINT = "/AMZ03S02";
const AMZ03S02_E01 = "AMZ03S02_E01"; // 对应handleInit
const AMZ03S02_E02 = "AMZ03S02_E02"; // 对应handleInsert

export async function load({}: LoadEvent) {
	const apiService = new ApiService();
	try {
		// 构造初始化请求的ReqPackage（eventId=E01，form为空或初始值）
		const initReq: ReqPackage<AMZ03S02Form> = {
			eventId: AMZ03S02_E01,
			form: {} // 初始化时表单为空，后端handleInit可返回默认值
		};

		// 调用后端接口（POST请求，匹配Controller的dispatchAction）
		const response: ResPackage<AMZ03S02Form> = await apiService.post(
			API_ENDPOINT,
			initReq
		);

		// 检查后端响应状态
		if (response.code !== 200) {
			throw new Error(`初始化失败：${response.message}`);
		}

		// 返回初始化后的表单数据给页面
		return {
			initForm: response.form,
			apiMessage: response.message
		};
	} catch (error) {
		console.error("页面初始化失败:", error);
		return {
			initForm: {} as AMZ03S02Form,
			apiMessage: (error as Error).message || "初始化异常"
		};
	}	
}

export const actions: Actions = {
	default: async ({ request }) => {
		const apiService = new ApiService();
		const form: AMZ03S02Form = await request.json();

		// 构造ReqPackage（包含eventId和form）
		const req: ReqPackage<AMZ03S02Form> = { eventId: form.eventId, form: form };

		const response: ResPackage<AMZ03S02Form> = await apiService.post(
			API_ENDPOINT,
			req
		);

		return {
			success: response.code === 200,
			message: response.message,
			resultForm: response.form
		};
	}
};