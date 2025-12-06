import { JSON_GET_OPTIONS, JSON_POST_OPTIONS } from "$lib/constant/request";
import type { ResPackage } from "$lib/types/api/payload";
import type { FormBase } from "$lib/types/form/FormBase";

export class ApiService {
	private readonly baseUrl: string;

	constructor() {
		// 提供默认值以防环境变量未设置
		this.baseUrl = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080';
		
		// 验证环境变量配置
		if (!import.meta.env.VITE_API_BASE_URL) {
			console.warn('未配置VITE_API_BASE_URL环境变量，使用默认值: http://localhost:8080');
		}
	}
	
	/**
	 * 发送GET请求
	 * @param endpoint API端点路径
	 * @param params URL查询参数
	 * @returns 类型化的API响应
	 */
	async get<T extends FormBase>(endpoint: string, params?: Record<string, string>): Promise<ResPackage<T>> {
		try {
			const url = new URL(endpoint, this.baseUrl);
			
			if (params) {
				Object.entries(params).forEach(([key, value]) => 
					url.searchParams.append(key, value)
				);
			}
			
			const response = await fetch(url, JSON_GET_OPTIONS);
			
			// 检查响应状态
			if (!response.ok) {
				throw new Error(`API请求失败: ${response.status} ${response.statusText}`);
			}
			
			const data = await response.json();
			return data as ResPackage<T>;
		} catch (error) {
			console.error(`GET请求失败 [${endpoint}]:`, error);
			throw error;
		}
	}
	
	/**
	 * 发送POST请求
	 * @param endpoint API端点路径
	 * @param body 请求体数据（任意类型）
	 * @returns 类型化的API响应
	 */
	async post<T extends FormBase>(endpoint: string, body?: any): Promise<ResPackage<T>> {
		try {
			const url = new URL(endpoint, this.baseUrl);
			
			const requestOptions: RequestInit = {
				...JSON_POST_OPTIONS, // 扩展POST常量
				body: body !== undefined ? JSON.stringify(body) : undefined
			};

			
			const response = await fetch(url, requestOptions);
			
			// 检查响应状态
			if (!response.ok) {
				throw new Error(`API请求失败: ${response.status} ${response.statusText}`);
			}
			
			const data = await response.json();
			return data as ResPackage<T>;
		} catch (error) {
			console.error(`POST请求失败 [${endpoint}]:`, error);
			throw error;
		}
	}
}