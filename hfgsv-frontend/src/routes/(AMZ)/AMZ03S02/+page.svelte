<script lang="ts">
	import { JSON_POST_OPTIONS } from "$lib/constant/request";
	import type { AMZ03S02Form } from "$lib/types/form/AMZ/AMZForms";
	export let initForm: AMZ03S02Form;

	let form: AMZ03S02Form = { ...initForm };

	async function submitInsert() {
		try {
			form.eventId = "AMZ03S02_E02";
			const response = await fetch("/AMZ03S02", {
				...JSON_POST_OPTIONS,
				body: JSON.stringify(form),
			});

			const result = await response.json();

			if (result.resultForm) {
				form = { ...result.resultForm }; 
			}
		} catch (error) {

		}
	}
</script>

<div>
	<!-- 表单内容（双向绑定到formData） -->
	<div>
	<label for="userId">用户ID：</label> <!-- for对应input的id -->
	<input 
		id="userId"
		type="text" 
		bind:value={form.userId} 
		name="userId" 
		required 
	/>
	</div>
	<button 
		type="button" 
		on:click={submitInsert}
	>
		提交插入
	</button>
</div>