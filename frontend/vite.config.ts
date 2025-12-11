import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
    plugins: [react()],
    server: {
        proxy: {
            // anything starting with /api will be forwarded to Spring Boot on 8080
            '/api': 'http://localhost:8080',
        },
    },
    test: {
        environment: 'jsdom',                // simulates a browser for React components
        globals: true,                       // allows using 'describe', 'it', 'expect' globally
        setupFiles: './src/test/setup.ts',   // file to run before tests start
        server: {
            deps: {
                inline: ["@mui/x-data-grid"],
            },
        },
    },
})
