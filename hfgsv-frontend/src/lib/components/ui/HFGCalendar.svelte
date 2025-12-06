<script lang="ts">
    import HFGButton from '$lib/components/ui/HFGButton.svelte';

    // 定义日期项类型
    interface CalendarDay {
        day: number;
        currentMonth: boolean;
        weekday?: number;
    }

    // 当前显示的年月
    let currentDate = new Date();
    let currentYear = currentDate.getFullYear();
    let currentMonth = currentDate.getMonth(); // 0-11

    // 星期标题（周一到周日）
    const weekdays = ['一', '二', '三', '四', '五', '六', '日'];

    // 月份切换
    const prevMonth = () => {
        if (currentMonth === 0) {
            currentMonth = 11;
            currentYear--;
        } else {
            currentMonth--;
        }
    };

    const nextMonth = () => {
        if (currentMonth === 11) {
            currentMonth = 0;
            currentYear++;
        } else {
            currentMonth++;
        }
    };

    // 生成日历数据
    $: generateCalendarData = (): CalendarDay[] => {
        const firstDayOfMonth = new Date(currentYear, currentMonth, 1);
        const lastDayOfMonth = new Date(currentYear, currentMonth + 1, 0);
        
        const firstDayWeekday = firstDayOfMonth.getDay() || 7;
        const daysInMonth = lastDayOfMonth.getDate();
        
        // 上月最后几天
        const prevMonthLastDay = new Date(currentYear, currentMonth, 0).getDate();
        const prevMonthDays: CalendarDay[] = Array.from({ length: firstDayWeekday - 1 }, (_, i) => ({
            day: prevMonthLastDay - (firstDayWeekday - 2 - i),
            currentMonth: false,
            weekday: undefined
        }));
        
        // 本月日期
        const currentMonthDays: CalendarDay[] = Array.from({ length: daysInMonth }, (_, i) => ({
            day: i + 1,
            currentMonth: true,
            weekday: (firstDayWeekday + i) % 7 || 7
        }));
        
        // 下月开头几天（凑够6行=42天）
        const totalDays = prevMonthDays.length + currentMonthDays.length;
        const nextMonthDays: CalendarDay[] = Array.from({ length: 42 - totalDays }, (_, i) => ({
            day: i + 1,
            currentMonth: false,
            weekday: undefined
        }));
        
        return [...prevMonthDays, ...currentMonthDays, ...nextMonthDays];
    };

    $: calendarData = generateCalendarData();
    $: formattedMonth = String(currentMonth + 1).padStart(2, '0'); // 补零为两位月份
</script>

<div class="bg-white rounded-lg shadow-md p-4 w-full max-w-lg mx-auto">
    <!-- 顶部控制栏 -->
    <div class="flex justify-between items-center mb-4">
        <HFGButton size="sm" color="secondary" onClick={prevMonth}>&lt;</HFGButton>
        <h2 class="text-lg font-bold text-gray-800">
            {currentYear}/{formattedMonth}
        </h2>
        <HFGButton size="sm" color="secondary" onClick={nextMonth}>&gt;</HFGButton>
    </div>

    <!-- 星期标题行 -->
    <div class="grid grid-cols-7 mb-2">
        {#each weekdays as weekday}
        <div class="text-center text-sm font-medium text-gray-600 py-2 aspect-square flex items-center justify-center">
            {weekday}
        </div>
        {/each}
    </div>

    <!-- 日期网格（正方形格子） -->
    <div class="grid grid-cols-7 gap-1">
        {#each calendarData as date, index}
        <div 
            class={`
                aspect-square flex items-center justify-center rounded-md text-sm font-bold cursor-pointer
                ${!date.currentMonth 
                    ? 'text-gray-400 bg-gray-50' 
                    : `bg-blue-100 ${date.weekday === 6 || date.weekday === 7 ? 'text-rose-500' : 'text-white'}`}
            `}
        >
            {date.day}
        </div>
        {/each}
    </div>
</div>