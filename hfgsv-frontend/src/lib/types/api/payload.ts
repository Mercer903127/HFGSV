import type { FormBase } from "../form/FormBase";

/**
 * API响应通用类型定义
 */
export interface ResPackage<T extends FormBase = FormBase> {
    code: number; // 状态码（如200=成功，500=失败）
    /**
     * 操作是否成功
     */
    success: boolean;
    
    /**
     * 响应消息
     */
    message: string;
    
    /**
     * 响应数据
     */
    form?: T;
    
    /**
     * 错误码（如果有）
     */
    errorCode?: string;
    
    /**
     * 错误详情（如果有）
     */
    errorDetails?: string;
}

/**
 * API请求通用类型定义
 */
export interface ReqPackage<T extends FormBase = FormBase> {
    /**
     * 响应数据
     */
    form?: T;

    eventId?: string;
}