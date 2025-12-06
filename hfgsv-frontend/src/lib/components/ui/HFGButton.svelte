<script lang="ts">
	type ButtonSize = 'sm' | 'md' | 'lg';
	type ButtonColor = 'primary' | 'secondary' | 'success' | 'danger' | 'warning' | 'info';
	type ButtonType = 'button' | 'submit' | 'reset';

	// Props
	export let size: ButtonSize = 'md';
	export let color: ButtonColor = 'primary';
	export let onClick: (e: MouseEvent) => void = () => {};
	export let type: ButtonType = 'button';
	export let disabled = false;
	export let rounded = true;

	// 计算按钮样式（柔和色调 + 白色粗体文字）
	$: sizeClasses = {
		sm: 'px-2 py-1 text-xs',
		md: 'px-4 py-2 text-sm',
		lg: 'px-6 py-3 text-lg'
	}[size];

	$: colorClasses = {
		// 柔和色调 + 强制白色文字
		primary: 'bg-blue-500 text-white hover:bg-blue-600 focus:ring-blue-400',
		secondary: 'bg-gray-500 text-white hover:bg-gray-600 focus:ring-gray-400',
		success: 'bg-green-500 text-white hover:bg-green-600 focus:ring-green-400',
		danger: 'bg-red-500 text-white hover:bg-red-600 focus:ring-red-400',
		warning: 'bg-amber-500 text-white hover:bg-amber-600 focus:ring-amber-400',
		info: 'bg-cyan-500 text-white hover:bg-cyan-600 focus:ring-cyan-400'
	}[color];

	$: baseClasses = `
		font-bold transition-all duration-200 focus:outline-none focus:ring-2 focus:ring-offset-2
		${rounded ? 'rounded-md' : 'rounded-none'}
		${disabled ? 'opacity-50 cursor-not-allowed' : 'cursor-pointer'}
		text-white  /* 强制白色文字，确保优先级 */
	`;
</script>

<button
	{type}
	{disabled}
	class={`${baseClasses} ${sizeClasses} ${colorClasses}`}
	on:click={onClick}
>
	<slot />
</button>