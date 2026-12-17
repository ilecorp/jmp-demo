import { createRouter, createWebHistory } from "vue-router";

import News from "../view/News.vue";

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: "/customRoute",
      name: "customRoute",
      component: {},
    },
    {
      path: "/home/news",
      name: "News",
      component: News,
    },
  ],
});

export { router };
