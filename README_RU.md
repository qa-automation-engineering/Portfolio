# Инженерное портфолио Backend SDET

Автоматизация Java-бэкендов, надёжность распределённых систем и диагностика производительности. Каждый кейс связывает инженерную задачу с исходным кодом, воспроизводимым запуском и результатами проверок.

[English](README.md) · [Профиль](https://github.com/qa-automation-engineering) · [Компетенции и подтверждения](skills/evidence-matrix.md) · [Проверка сертификата](Certificates/README.md) · [Резюме HH](https://hh.ru/resume/4ab050faff117af82e0039ed1f75694a414b50) · [Хабр Карьера](https://career.habr.com/maksb777)

## Инженерные инструменты и распределённые системы

| Проект | Задача и реализация | Что проверить |
| --- | --- | --- |
| **[CausalQA](projects/causalqa.md)** | Сравнение двух версий backend-системы, проверка бизнес-инвариантов и сокращение воспроизводящего ошибку сценария. Java 21, Spring Boot, React, наблюдения SQL/Kafka/gRPC. | [Релиз 1.0.0](https://github.com/qa-automation-engineering/CausalQA/releases/tag/v1.0.0) · [641 Maven-тест; семь приёмочных workflow](https://github.com/qa-automation-engineering/CausalQA/blob/main/docs/verification-1.0.0.md) |
| **[QA IncidentLab](projects/incidentlab.md)** | Воспроизведение конкурентных ошибок транзакций и инфраструктурных отказов Java-сервисов с PostgreSQL, Kafka и Toxiproxy. | [32 распределённых эксперимента; четыре внесённых дефекта; шесть инвариантов](https://github.com/qa-automation-engineering/qa-incidentlab/blob/v1.0.0/docs/REPORT.md) |
| **[OrderFlow](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform)** | Проверка заказа в пяти Spring Boot-сервисах: контракты, события, идемпотентность, компенсации и восстановление. | [210 сценариев, 630 исполнений в трёх прогонах, восемь внесённых дефектов](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/blob/main/docs/evidence/results.json) |
| **[LoadTrace QA](projects/loadtrace-qa.md)** | Нагрузочные сценарии k6, сопоставление графиков задержек и ошибок, сравнение версий и пороги производительности в CI. Go, React, SQLite. | [Интерактивная запись прогона](https://qa-automation-engineering.github.io/loadtrace-qa/) · [Готовый релиз](https://github.com/qa-automation-engineering/loadtrace-qa/releases/latest) |
| **[QA TestForge](projects/testforge.md)** | Генерация Java-тестов контрактов REST Assured из поддерживаемых OpenAPI/Postman-описаний с JUnit 5 или TestNG. Локальное приложение на Go. | [Windows-релиз 0.2.2](https://github.com/qa-automation-engineering/qa-testforge/releases/tag/v0.2.2) · [Архитектура](https://github.com/qa-automation-engineering/qa-testforge/blob/main/docs/ARCHITECTURE.md) |

## Прикладные кейсы тестирования

| Кейс | Инженерная задача | Зафиксированный результат |
| --- | --- | --- |
| **[Banking Performance Lab](projects/banking-performance.md)** | Диагностика узкого места PostgreSQL через Gatling/JMeter и измерения JVM; сравнение составного индекса при одинаковой нагрузке. | [Медиана p95: 23 → 10 мс; три прогона каждой версии](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/reports/results.json) |
| **[Banking E2E Automation](projects/banking-e2e.md)** | Проверки ипотечного приложения через API, браузер, БД и BDD. Java 21, Selenium/Selenide, TestNG, REST Assured, PostgreSQL. | [122 уникальных кейса; 244 исполнения Chrome/Edge](https://github.com/qa-automation-engineering/banking-e2e-automation/blob/main/evidence/ci/hosted-verification.json) |
| **[API Access Control & Reliability](projects/api-access-control.md)** | Проверка жизненного цикла API-ключей, изоляции владельцев, конкурентных квот и поведения при отказах БД. | [30 методов JUnit, 16 проверок схем ответов, четыре внесённых дефекта](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/docs/EVIDENCE_INDEX.md) |

## Роль технологий

| Язык | Назначение |
| --- | --- |
| Java 21 | Backend-сервисы, доменные модели, основные API/UI/интеграционные тесты и движок CausalQA |
| Go | Локальные приложения QA TestForge и LoadTrace |
| Python | Управление экспериментами, синтетические данные, независимая обработка результатов и проверки выпуска |
| TypeScript / React | Рабочие веб-интерфейсы и диагностические дашборды |
| SQL | Проверки БД, проекции данных, анализ и оптимизация запросов |

## Вклад в открытый код

- [TestNG №3698](https://github.com/testng-team/testng/pull/3698): воспроизводимые измерения производительности больших наборов тестов — PR открыт.
- [TestNG №3699](https://github.com/testng-team/testng/pull/3699): сохранение CLI-фильтров при записи и чтении XML-набора тестов — PR открыт.

В отчётах указаны проверенная версия кода, нагрузка и среда. Измерения относятся к контролируемым тестовым стендам с синтетическими данными.
