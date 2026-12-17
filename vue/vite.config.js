import vue from "@vitejs/plugin-vue";
import { fileURLToPath, URL } from "node:url";
import { defineConfig } from "vite";
import vueDevTools from "vite-plugin-vue-devtools";

export default defineConfig({
  build: {
    chunkSizeWarningLimit: 1000, // увеличиваем лимит предупреждения
    rollupOptions: {
      output: {
        manualChunks: (id) => {
          if (id.includes("node_modules/vue/") || id.includes("node_modules/vue-router/")) {
            return "vue";
          }
          if (id.includes("node_modules/element-plus/")) {
            return "element-plus";
          }
          if (id.includes("node_modules/axios/")) {
            return "axios";
          }

          if (id.includes("node_modules/pdfjs-dist/")) {
            return "vendor-pdf";
          }
          if (id.includes("node_modules/jodit-vue/") || id.includes("node_modules/jodit/")) {
            return "vendor-jodit";
          }
          if (id.includes("node_modules/ace-builds/")) {
            return "vendor-ace";
          }
          if (id.includes("node_modules/keycloak-js/")) {
            return "vendor-keycloak";
          }
          if (id.includes("node_modules/@vueuse/")) {
            return "vendor-vueuse";
          }

          if (id.includes("vue-core/dist-lib/")) {
            return "jmp-core";
          }
        },
      },
    },
  },
  plugins: [vue(), vueDevTools()],
  resolve: {
    alias: {
      "@": fileURLToPath(new URL("./src", import.meta.url)),
    },
    dedupe: ["vue", "vue-router", "element-plus"],
  },
  server: {
    port: 4041,
    proxy: {
      "/jmp-api": {
        target: "http://localhost:4002",
        changeOrigin: true,
      },
    },
  },
  preview: {
    port: 4042,
    strictPort: true, // Если порт занят, Vite выдаст ошибку, а не займет случайный порт
  },
});
