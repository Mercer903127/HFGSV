<script lang="ts">
	import '../app.css';
	import Submenu from '$lib/components/layout/HFGSubmenu.svelte';
	
	let { children } = $props();
</script>

<div class="flex h-screen bg-gray-50 overflow-hidden ">
	<aside class="shrink-0 h-full border-r border-gray-200">
		<Submenu />
	</aside>
	
	<div class="flex-1 bg-white flex flex-col h-full">
		<!-- 调整为：左侧文字固定宽度，右侧提示框撑满剩余空间 -->
		<div class="p-3 border-b border-gray-200 flex items-center gap-3">
			<!-- 左侧文字区：固定宽度，不被挤压 -->
			<div class="shrink-0">
				<p class="text-lg font-bold text-gray-800 tracking-tight">HFGSV</p>
				<p class="text-sm text-gray-500 mt-1">每日工数登录画面</p>
			</div>
			
			<!-- 右侧提示框：撑满右侧所有空间（与下方主内容区同宽） -->
			<div class="flex-1 p-3 max-w-7xl bg-blue-50 border border-blue-100 rounded-lg">
				<p class="text-sm text-blue-700">
					系统当前运行在虚拟登录模式下 - 仅用于测试和演示
				</p>
			</div>
		</div>
		
		<div class="flex-1 p-4 overflow-auto">
			{@render children()}
		</div>
	</div>
</div>