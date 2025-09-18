# frontend

## 环境配置

```bash
# 安装NodeJS https://nodejs.org/zh-cn/download/
curl -o- https://fnm.vercel.app/install | bash
fnm install 22

# 创建Vue项目
npm create vue@latest
◇  Project name:
│  frontend
│
◇  Select features to include in your project:
│  TypeScript
│  Router (SPA development)
│  Pinia (state management)

# 初始化Vue项目组件
cd frontend && npm install

# 安装插件
npm install axios pinia-plugin-persistedstate element-plus @element-plus/icons-vue
npm install monaco-editor @monaco-editor/loader 
npm install @stomp/stompjs sockjs-client
npm install -D @types/node sass-embedded unplugin-auto-import unplugin-vue-components
npm install -D @types/sockjs-client

# Markdown-It插件 https://mdit-plugins.github.io/zh/
npm install markdown-it @mdit/plugin-katex @mdit/plugin-img-size @mdit/plugin-tasklist

# 启动项目
npm run dev
```


启用pinia持久化
```js
(main.js)
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'

const app = createApp(App)
const pinia = createPinia();
pinia.use(piniaPluginPersistedstate)
app.use(pinia)
```


启用AutoImport
启用Components
```js
(vite.config.js)
import AutoImport from 'unplugin-auto-import/vite'
import Components from 'unplugin-vue-components/vite'
import { ElementPlusResolver } from 'unplugin-vue-components/resolvers'

export default defineConfig({
    ......
    plugins: [
        vue(),
        AutoImport({
            imports: ["vue", "vue-router", "pinia"],
            resolvers: [ElementPlusResolver({ importStyle: "sass" })],
        }),
        Components({
            resolvers: [ElementPlusResolver({ importStyle: "sass" })],
        }),
    ]
})
```

启用模板样式
```js
(vite.config.js)
export default defineConfig({
    ......
    css: {
        preprocessorOptions: {
            scss: {
                additionalData: `
          @use "@/styles/element/index.scss" as *;
          @use "@/styles/var.scss" as *;
        `,
            }
        }
    }
})

(main.js)
import '@/styles/common.scss'

// https://www.iconfont.cn/
(index.html)
  <head>
    ......
    <link rel="stylesheet" href="//at.alicdn.com/t/c/font_4863787_8qicqj1wqm4.css">
  </head>
```

