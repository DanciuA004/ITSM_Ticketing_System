import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
    plugins: [react()],
    test: {
        environment: 'jsdom',            // simulates a browser for React components
        globals: true,                   // allows using 'describe', 'it', 'expect' globally
        setupFiles: './src/test/setup.ts', // file to run before tests start
    },
})