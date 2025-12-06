<script lang="ts">

</script>

<!-- 头部导航 - Logo最左，用户区域最右 -->
<header class="bg-white border-b border-gray-200 sticky top-0 z-10">
	<div class="w-full px-4 sm:px-2 lg:px-0">
		<div class="max-w-full mx-auto flex justify-between items-center h-14">
			<!-- Logo和品牌名称 - 完全靠左 -->
			<div class="flex items-center">
				<a href="/" class="flex items-center">
					<span class="text-lg font-semibold text-gray-800">HFG SV 系统</span>
				</a>
				
				<!-- 桌面端导航菜单 -->
				<nav class="hidden md:ml-6 md:flex md:space-x-5">
					<a href="/dashboard" class="text-gray-600 hover:text-gray-900 px-2 py-1 text-sm font-medium">仪表盘</a>
					<a href="/manage" class="text-gray-600 hover:text-gray-900 px-2 py-1 text-sm font-medium">数据管理</a>
					<a href="/reports" class="text-gray-600 hover:text-gray-900 px-2 py-1 text-sm font-medium">报表分析</a>
					<a href="/settings" class="text-gray-600 hover:text-gray-900 px-2 py-1 text-sm font-medium">系统设置</a>
				</nav>
			</div>
			
			<!-- 用户菜单 - 完全靠右 -->
			<div class="flex items-center space-x-3">
				<button class="text-gray-500 hover:text-gray-700">
					<span class="sr-only">查看通知</span>
					<svg class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
						<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 17h5l-1.405-1.405A2.032 2.032 0 0118 14.158V11a6.002 6.002 0 00-4-5.659V5a2 2 0 10-4 0v.341C7.67 6.165 6 8.388 6 11v3.159c0 .538-.214 1.055-.595 1.436L4 17h5m6 0v1a3 3 0 11-6 0v-1m6 0H9" />
					</svg>
				</button>
				
				<div class="relative">
					<button class="flex items-center text-sm font-medium text-gray-700 hover:text-gray-900 focus:outline-none">
						<img class="h-7 w-7 rounded-full" src="https://picsum.photos/200/200" alt="用户头像" />
						<span class="ml-1.5 hidden md:block">管理员</span>
						<svg class="ml-1 h-4 w-4" fill="none" viewBox="0 0 24 24" stroke="currentColor">
							<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
						</svg>
					</button>
				</div>
				
				<!-- 移动端菜单按钮 -->
				<button class="md:hidden text-gray-500 hover:text-gray-700">
					<span class="sr-only">打开主菜单</span>
					<svg class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
						<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16" />
					</svg>
				</button>
			</div>
		</div>
	</div>
</header>