<template>
  <div class="welcome-div background-div">
    <div class="area-div">
      <div class="news-div news-row">
        <div class="news-date-col">
          <p class="when">2026.06.29</p>
        </div>

        <div class="news-body-col">
          <h2 class="news-title">Модуль задач</h2>
          <p class="news-text">
            На соседней вкладке можно увидеть все свои текущие задачи. Каждая содержит подробное описание требуемого от
            вас действия. Обычно это стандартные опции: согласовать или отклонить. При отклонении потребуется указать
            соответствующие замечания, на которые будет получен ответ.
          </p>
        </div>
      </div>

      <div class="news-div news-row">
        <div class="news-date-col">
          <p class="when">2026.06.15</p>
        </div>

        <div class="news-body-col">
          <h2 class="news-title">Запрос в техническую поддержку</h2>
          <p class="news-text">
            Напоминаем, что вы всегда можете задать вопрос технической поддержке прямо внутри системы:
            <strong>Помощь / Создать запрос</strong> или наберите в поиске <strong>помощь</strong>.
          </p>
        </div>
      </div>

      <div class="news-div news-row">
        <div class="news-date-col">
          <p class="when">2026.06.02</p>
        </div>

        <div class="news-body-col">
          <h2 class="news-title">Совет: ссылки</h2>
          <p class="news-text">
            Большинство ссылок JMatrixPlatform имеют отличительный цвет и поддерживают два режима открытия: через
            <strong>левую</strong> кнопку мыши (открывает ссылку в соответствии с заданной платформой настройкой) и
            через <strong>среднюю</strong> кнопку мыши (колёсико - открывает в новой вкладке, что позволяет параллельно
            открывать несколько важных страниц для сравнения и аналитики). Попробуйте:
            <span class="cell-link" @mousedown="handleMouseDown($event)">профиль</span>.
          </p>
        </div>
      </div>

      <div class="news-div news-row">
        <div class="news-date-col">
          <p class="when">2026.06.01</p>
        </div>

        <div class="news-body-col">
          <h2 class="news-title">Добро пожаловать!</h2>
          <p class="news-text">На этой странице будут публиковаться новости и обновления системы.</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { JConstants } from "@ilecorp/jmp-vue-core";
import { inject } from "vue";

const props = defineProps({
  routeParams: {
    type: Object,
    required: true,
  },
  routeQuery: Object,
  requestBody: Object,
  metaComponent: Object,
});

const stateHolder = inject(JConstants.CONST_HOLDER_STATE);

const handleMouseDown = (event) => {
  if (event.button === 1) {
    event.preventDefault();
    window.open("../form/AFProfileView?header=Мой профиль", "_blank");

    return;
  } else {
    if (event.button === 0) {
      stateHolder.adffnLoadComponent("../form/AFProfileView", { target: "TOP", header: "Мой профиль" }, {});
    }
  }
};
</script>

<style scoped>
.welcome-div {
  display: flex;
  width: 100%;
  height: 100%;
  border-top: 1px solid var(--jmatrix-color-border);
  border-left: none;
}

.area-div {
  margin: 10px;
  width: 100%;
  max-width: 800px;
  overflow-y: auto;
  display: flex;
  gap: 10px;
  flex-direction: column;
}

.news-row {
  display: flex;
  align-items: flex-start;
  gap: 20px;
  padding: 15px 0;
  background-color: var(--jmp-color-primary-3);
  border-radius: var(--jmp-border-radius);
}

.news-date-col {
  flex: 0 0 100px;
  text-align: right;
}

.when {
  margin: 0;
  font-size: 14px;
  color: #888888;
  font-weight: 500;
}

.news-body-col {
  flex: 1;
  padding-left: 20px;
  border-left: 1px solid var(--jmp-color-primary-4);
}

.news-title {
  margin: 0 0 8px 0;
  font-size: 16px;
  font-weight: bold;
  line-height: 1.2;
  color: var(--jmp-color-text-secondary);
}

.news-text {
  margin: 0;
  font-size: 14px;
  color: var(--jmp-color-text-primary);
  line-height: 1.5;
}
</style>
