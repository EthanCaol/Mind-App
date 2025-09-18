import App from '@/App.vue'
import router from "@/router"
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'

// 用自定义样式覆盖ElementPlus默认样式
import 'element-plus/theme-chalk/dark/css-vars.css'
import './styles/index.scss'

import ElementPlus from 'element-plus'
import zhCn from 'element-plus/es/locale/lang/zh-cn'

const app = createApp(App)
const pinia = createPinia()
pinia.use(piniaPluginPersistedstate)

app.use(pinia)
app.use(router)
app.use(ElementPlus, { locale: zhCn })

app.mount('#app')
