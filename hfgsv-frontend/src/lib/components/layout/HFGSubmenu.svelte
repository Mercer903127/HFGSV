<script lang="ts">
    import Icon from '@iconify/svelte';

    const handleLogout = () => {
        console.log('执行登出操作');
    };
</script>

<!-- Submenu容器：固定高度，与主画面横线对齐布局 -->
<div class="flex flex-col w-56 bg-white h-full p-2 overflow-hidden">
    <!-- X图标区域：与主画面横线同高度，占据上方空间 -->
    <div class="h-16 flex items-start">
        <button class="p-1 m-1 rounded-full hover:bg-gray-100 transition-colors">
            <Icon 
                icon="heroicons-solid:x" 
                class="h-5 w-5 text-gray-800" 
                inline
                aria-label="关闭侧边栏"
            />
        </button>
    </div>

    <!-- 按钮区域：下移，与主画面横线“对齐分隔” -->
    <div class="flex-1 space-y-0.5 px-1 overflow-y-auto">
        <!-- 主页按钮（整体下移，营造被虚拟线隔开的效果） -->
        <div class="flex items-center gap-2 p-2 rounded-full hover:bg-gray-100 cursor-pointer transition-colors">
            <Icon icon="heroicons-solid:home" class="h-5 w-5 text-gray-800" inline aria-label="主页" />
            <span class="text-base font-medium text-gray-900">ホーム</span>
        </div>
        
        <!-- 其他菜单项（搜索/通知等）保持不变 -->
        <div class="flex items-center gap-2 p-2 rounded-full hover:bg-gray-100 cursor-pointer transition-colors">
            <Icon icon="heroicons-solid:magnifying-glass" class="h-5 w-5 text-gray-800" inline aria-label="搜索话题" />
            <span class="text-base font-medium text-gray-900">話題を検索</span>
        </div>
        
        <div class="flex items-center gap-2 p-2 rounded-full hover:bg-gray-100 cursor-pointer transition-colors relative">
            <Icon icon="heroicons-solid:bell" class="h-5 w-5 text-gray-800" inline aria-label="通知" />
            <span class="text-base font-medium text-gray-900">通知</span>
            <span class="absolute -top-0.5 -right-0.5 bg-blue-500 text-white text-xs rounded-full w-4 h-4 flex items-center justify-center">19</span>
        </div>
    </div>

    <!-- 底部用户卡片 -->
    <div class="flex items-center gap-3 p-3 rounded-lg hover:bg-gray-100 transition-colors">
        <div class="w-10 h-10 rounded-full overflow-hidden">
            <img src="https://via.placeholder.com/40" alt="ユーザーアイコン" class="w-full h-full object-cover" />
        </div>
        <div class="flex-1 min-w-0">
            <p class="font-medium text-gray-900 truncate">用户名</p>
            <p class="text-sm text-gray-500 truncate">@mercer_kramer</p>
        </div>
        <button class="p-1 rounded-full hover:bg-gray-200 transition-colors">
            <Icon icon="heroicons-solid:ellipsis-vertical" class="h-4 w-4 text-gray-600" inline aria-label="更多操作" />
        </button>
    </div>
</div>