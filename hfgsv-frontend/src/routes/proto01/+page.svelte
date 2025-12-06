<script lang="ts">
	import HFGButton from '$lib/components/ui/HFGButton.svelte';

// 导入官方$lib别名下的类型
import type { ApiResult } from '$lib/types/api/apiResult';
import type { Proto01Form } from '$lib/types/proto/proto';

// 为变量添加TS类型注解
let helloMsg: string = "";
let userForm: Proto01Form | null = null; // 改为直接接收Form对象
let username: string = "";
let email: string = "";
let nameInput: string = "Svelte";

// GET请求（返回string类型数据）
async function getHello() {
	try {
	const url = new URL("http://localhost:8080/proto01");
	url.searchParams.append("eventId", "Proto01_E01");
	url.searchParams.append("name", nameInput);

	const res = await fetch(url, {
		method: "GET",
		headers: { "Content-Type": "application/json" }
	});

	// 明确指定响应类型为ApiResult<string>
	const data: ApiResult<string> = await res.json();
	if (data.code === 200) {
		helloMsg = data.data;
	}
	} catch (err) {
	console.error("GET请求失败：", err);
	}
}

// POST请求（返回Proto01Form类型数据）
async function postUser() {
	try {
	const res = await fetch("http://localhost:8080/proto01", {
		method: "POST",
		headers: { "Content-Type": "application/json" },
		body: JSON.stringify({
		eventId: "Proto01_E02",
		username,
		email,
		msg: "用户提交数据",
		timestamp: new Date().getTime().toString(),
		moduleFlag: "proto" // 补充ProtoFormBase的字段
		})
	});

	// 明确指定响应类型为ApiResult<Proto01Form>
	const data: ApiResult<Proto01Form> = await res.json();
	if (data.code === 200) {
		userForm = data.data; // 直接存储Form对象
	}
	} catch (err) {
	console.error("POST请求失败：", err);
	}
}
</script>

<h1>前后端交互测试（Proto01模块）</h1>

<!-- GET请求区域 -->
<div style="margin-bottom: 20px;">
<input 
	type="text" 
	bind:value={nameInput} 
	placeholder="输入问候名称" 
	style="margin-right: 10px; padding: 4px;"
>
<button on:click={getHello}>调用GET接口（Proto_E01）</button>
{#if userForm}
	<p style="color: #4CAF50;">后端返回：{userForm.message}</p>
{/if}
</div>

<hr>

<!-- POST请求区域（改为渲染Form对象属性） -->
<div style="margin: 10px 0;">
<input 
	type="text" 
	bind:value={username} 
	placeholder="输入用户名" 
	style="margin-right: 10px; padding: 4px;"
>
<input 
	type="email" 
	bind:value={email} 
	placeholder="输入邮箱" 
	style="margin-right: 10px; padding: 4px;"
>
<button on:click={postUser}>调用POST接口（Proto_E02）</button>
</div>

{#if userForm}
<div style="color: #2196F3;">
	<h4>用户信息详情：</h4>
	<p>用户名：{userForm.username}</p>
	<p>邮箱：{userForm.email}</p>
	<p>提示：{userForm.message}</p>
	<p>时间戳：{userForm.timestamp}</p>
	<!-- 如需保留JSON格式化显示 -->
	<pre style="margin-top: 10px;">{JSON.stringify(userForm, null, 2)}</pre>
</div>
{/if}

<hr>

<div style="margin: 10px 0;">
	<HFGButton color="warning">下载</HFGButton>
</div>