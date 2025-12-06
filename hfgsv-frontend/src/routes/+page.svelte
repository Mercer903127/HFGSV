<script>
	import { onMount } from 'svelte';
	import { browser } from '$app/environment';
	import { goto } from '$app/navigation';
	import HFGButton from '$lib/components/ui/HFGButton.svelte';
	import HFGCalendar from '$lib/components/ui/HFGCalendar.svelte';

	onMount(async () => {
		if (!browser) return;

		try {
			// 发送请求到后端根路径获取重定向信息
			const response = await fetch('http://localhost:8080/', {
				method: 'GET',
				headers: {
					'Content-Type': 'application/json',
				},
			});

			if (!response.ok) {
				throw new Error(`后端响应错误: ${response.status}`);
			}

			const data = await response.json();
			
			// 检查响应是否有效且包含必要的字段
			if (data && data.code === 200 && data.data) {
				const result = data.data;
				
				// 根据响应的重定向URL进行跳转
				if (result.redirectUrl && result.redirectUrl !== '#') {
					await goto(result.redirectUrl);
				}
			} else {
				// 响应异常，不再默认跳转
				console.error('根路径请求失败:', data.message || '未知错误');
			}
		} catch (error) {
			// 网络错误或其他异常，不再默认跳转
			console.error('根路径请求失败:', error);
		}
	});
	</script>

<div class="flex flex-col items-center justify-center h-full py-8">
	<div class="text-center">
		<h1 class="text-3xl font-bold text-gray-800 mb-4">系统加载中...</h1>
		<p class="text-gray-600">正在检查登录配置，请稍候...</p>
	</div>
	<div class="space-y-4 p-6">
		<!-- 小尺寸 + 不同颜色 -->
		<div class="space-x-3">
			<HFGButton size="sm" color="primary">小号主按钮</HFGButton>
			<HFGButton size="sm" color="success">小号成功按钮</HFGButton>
			<HFGButton size="sm" color="warning">小号警告按钮</HFGButton>
		</div>

		<!-- 中尺寸（默认） + 不同颜色 -->
		<div class="space-x-3">
			<HFGButton color="secondary">中号次要按钮</HFGButton>
			<HFGButton color="danger" >中号危险按钮（带事件）</HFGButton>
			<HFGButton color="info">中号信息按钮</HFGButton>
		</div>

		<!-- 大尺寸 + 不同颜色 -->
		<div class="space-x-3">
			<HFGButton size="lg" color="primary">大号主按钮</HFGButton>
			<HFGButton size="lg" color="success">大号成功按钮</HFGButton>
			<HFGButton size="lg" color="danger" disabled>大号禁用危险按钮</HFGButton>
		</div>

		<!-- 特殊场景：非圆角 + 提交按钮 -->
		<div class="space-x-3 mt-4">
			<HFGButton type="submit" color="primary" rounded={false}>非圆角提交按钮</HFGButton>
			<HFGButton size="sm" type="reset" color="secondary" rounded={false}>小号重置按钮</HFGButton>
		</div>
	</div>
	<div class="p-6">
		<HFGCalendar />
	</div>
</div>
