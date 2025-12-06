// See https://svelte.dev/docs/kit/types#app.d.ts
// for information about these interfaces
declare global {
	namespace App {
		// interface Error {}
		// interface Locals {}
		// interface PageData {}
		// interface PageState {}
		// interface Platform {}
	}

	// 环境变量类型定义
	interface ImportMetaEnv {
		readonly VITE_API_BASE_URL: string;
		readonly VITE_APP_NAME: string;
		readonly VITE_ENVIRONMENT: string;
	}

	interface ImportMeta {
		readonly env: ImportMetaEnv;
	}
}

export {};
