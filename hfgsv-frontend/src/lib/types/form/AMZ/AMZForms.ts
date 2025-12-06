import type { FormBase } from "../FormBase";

export interface AMZFormBase extends FormBase {

}

// 匹配后端AMZ03S02Form的字段
export interface AMZ03S02Form extends AMZFormBase{
	userId?: string;
	userPwd?: string;
	fName?: string;
	pName?: string;
	depId?: string;
	athId?: string;
	hfgId?: string;
	eventId?: string; // 继承自FormBase的eventId
}