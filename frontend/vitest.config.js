import { defineConfig } from 'vitest/config'
import vue from '@vitejs/plugin-vue'
import { fileURLToPath, URL } from 'node:url'

export default defineConfig({
  plugins: [vue()],
  test: {
    // 测试环境
    environment: 'jsdom',
    // 全局测试配置
    globals: true,
    // 测试设置文件
    setupFiles: ['./tests/setup.js'],
    // 测试文件匹配模式
    include: ['tests/**/*.spec.js', 'tests/**/*.test.js'],
    // 排除目录
    exclude: ['node_modules', 'dist'],
    // 覆盖率配置
    coverage: {
      provider: 'v8',
      reporter: ['text', 'json', 'html'],
      reportsDirectory: './coverage',
      include: ['src/components/**/*.vue', 'src/utils/**/*.js', 'src/composables/**/*.js'],
      exclude: ['node_modules', 'tests'],
    },
    // 测试超时时间
    testTimeout: 10000,
    // 钩子超时时间
    hookTimeout: 10000,
  },
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url)),
    },
  },
})
