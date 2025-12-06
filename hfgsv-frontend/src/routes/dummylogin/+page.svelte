<script lang="ts">
	import { onMount } from 'svelte';
	import type { AMGUser } from '$lib/types/AMGUser';
	import { ApiService } from '$lib/services/apiService';
	
	// 用户列表数据
	let users: AMGUser[] = [];
	let loading = true;
	let error: string | null = null;
	
	// 页面加载时获取用户数据
	onMount(async () => {
		// 使用apiService获取用户数据
		try {
			// 创建ApiService实例
			const apiService = new ApiService();
			const result = await apiService.post('/dummy', {});
			
			if (result.success && result.data) {
				// 直接使用AMGUser类型
				users = result.data as AMGUser[];
			} else {
				throw new Error(result.message || '获取用户数据失败');
			}
		} catch (err: any) {
			error = err.message || '获取用户数据失败';
			console.error('获取用户列表失败:', err);
		} finally {
			loading = false;
		}
	});
</script>

<div class="py-8">
	<div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
		<!-- 附加说明信息 -->
		<div class="mt-6 p-4 bg-blue-50 border border-blue-100 rounded-lg">
			<p class="text-sm text-blue-700">
				系统当前运行在虚拟登录模式下 - 仅用于测试和演示
			</p>
		</div>
		
		<div class="bg-white overflow-hidden shadow rounded-lg">
			<div class="px-4 py-5 sm:p-6">
				<!-- 页面标题 -->
				<h1 class="text-3xl font-bold text-gray-900 mb-2">虚拟登录模式</h1>
				<p class="mt-2 text-sm text-gray-600 mb-4">请选择一个用户进行操作</p>
				
				<!-- 用户列表 -->
				<h2 class="text-lg font-medium text-gray-900 mb-4">用户列表</h2>
				
				{#if loading}
					<div class="text-center py-10">
						<p class="text-gray-500">加载用户数据中...</p>
					</div>
				{:else if error}
					<div class="text-center py-10">
						<p class="text-red-500">{error}</p>
					</div>
				{:else if users.length === 0}
					<div class="text-center py-10">
						<p class="text-gray-500">暂无用户数据</p>
					</div>
				{:else}
					<div class="overflow-x-auto">
						<table class="min-w-full divide-y divide-gray-200">
							<thead class="bg-gray-50">
								<tr>
									<th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
										ID
									</th>
									<th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
										用户名
									</th>
									<th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
										邮箱
									</th>
									<th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
										角色
									</th>
								</tr>
							</thead>
							<tbody class="bg-white divide-y divide-gray-200">
								{#each users as user}
									<tr class="hover:bg-gray-50 transition-colors">
										<td class="px-6 py-4 whitespace-nowrap text-sm text-gray-900">
											{user.userId}
										</td>
										<td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-gray-900">
											{`${user.pName || ''}${user.fName || ''}`.trim() || 'Unknown User'}
										</td>
										<td class="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
											{user.hfgId || 'No email'}
										</td>
										<td class="px-6 py-4 whitespace-nowrap">
											<span class="px-2 inline-flex text-xs leading-5 font-semibold rounded-full bg-green-100 text-green-800">
												{user.athId || 'User'}
											</span>
										</td>
									</tr>
								{/each}
							</tbody>
						</table>
					</div>
				{/if}
			</div>
		</div>

	</div>
</div>