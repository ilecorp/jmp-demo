import { createApp } from "vue";
import { router } from "./router";

import App from "@/App.vue";

import { JConstants, jmpBootstrapApp } from "@ilecorp/jmp-vue-core";

import en from "@/locales/en.json";
import ru from "@/locales/ru.json";

import "@/assets/base.css";

const app = createApp(App);

jmpBootstrapApp({
  clientApp: app,
  clientRouter: router,
  clientEnv: {
    [JConstants.VITE_JMP_API]: import.meta.env.VITE_JMP_API,
    [JConstants.VITE_JMP_KEYCLOAK_CLIENT]: import.meta.env.VITE_JMP_KEYCLOAK_CLIENT,
    [JConstants.VITE_JMP_KEYCLOAK_REALM]: import.meta.env.VITE_JMP_KEYCLOAK_REALM,
    [JConstants.VITE_JMP_KEYCLOAK_SERVER]: import.meta.env.VITE_JMP_KEYCLOAK_SERVER,
  },
  clientLocales: {
    ru: ru,
    en: en,
  },
});
