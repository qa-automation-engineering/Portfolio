# Портфолио Backend SDET

Специализируюсь на автоматизации тестирования REST API, распределённых систем и микросервисов на Java. Проектирую тестовые фреймворки, автоматизирую интеграционные и контрактные проверки, разрабатываю собственные инженерные инструменты для сокращения трудозатрат и получения воспроизводимых результатов.

[English](README.md) · [Профиль](https://github.com/qa-automation-engineering) · [Навыки и подтверждения](skills/evidence-matrix.md) · [Резюме HH](https://hh.ru/resume/4ab050faff117af82e0039ed1f75694a414b50) · [Хабр Карьера](https://career.habr.com/maksb777)

## Основные инженерные проекты

| Проект | Инженерная задача | Результат |
|---|---|---|
| **[CausalQA — анализ регрессий](https://github.com/qa-automation-engineering/CausalQA)** | Java 21 / Spring Boot, React/TypeScript. Сценарии baseline/candidate, наблюдения HTTP/gRPC/SQL/Kafka, бизнес-инварианты, проверяемые результаты и минимизация с новым воспроизведением. | [v1.0.0](https://github.com/qa-automation-engineering/CausalQA/releases/tag/v1.0.0) · [641 Maven-тест; 7 приёмочных workflow; установка Windows/Linux/контейнер](https://github.com/qa-automation-engineering/CausalQA/blob/main/docs/verification-1.0.0.md) |
| **[QA IncidentLab — Distributed Systems Reliability Lab](https://github.com/qa-automation-engineering/qa-incidentlab)** | Java 21 / Spring Boot, PostgreSQL, Kafka, Testcontainers, Toxiproxy. Контролируемые отказы, конкурентные транзакции, шесть независимых инвариантов и проверка первичных доказательств. | [Релиз v1.0.0](https://github.com/qa-automation-engineering/qa-incidentlab/releases/tag/v1.0.0) · [32 реальных распределённых эксперимента, 4/4 внесённых дефекта](https://github.com/qa-automation-engineering/qa-incidentlab/blob/v1.0.0/docs/REPORT.md) · [CI](https://github.com/qa-automation-engineering/qa-incidentlab/actions/runs/48795711017) |
| **[OrderFlow — Backend API Quality Platform](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform)** · [дашборд](https://qa-automation-engineering.github.io/OrderFlow-API-Quality-Platform/) | Java 21, Spring Boot, REST, gRPC, Kafka, PostgreSQL, Pact, Testcontainers. Пять микросервисов: транзакции, согласованность данных, асинхронные взаимодействия и восстановление после отказов. | [210 сценариев, 630/630 исполнений, 8/8 внесённых дефектов обнаружено](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/blob/main/docs/evidence/results.json) · [CI](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/actions/runs/48614143278) |
| **[QA TestForge](https://github.com/qa-automation-engineering/qa-testforge)** · [релиз Windows](https://github.com/qa-automation-engineering/qa-testforge/releases/tag/v0.2.2) | Собственный локальный инструмент генерации Java-автотестов из поддерживаемых OpenAPI и Postman-описаний на REST Assured с JUnit 5 или TestNG. | Опубликован v0.2.2: импорт, планирование, генерация, сборка, исполнение и отчётность в документированном объёме. |
| **[API Access Control & Reliability Lab](https://github.com/qa-automation-engineering/api-access-control-reliability-lab)** | Java API: интеграционные проверки, права доступа, изоляция данных, конкурентные операции и надёжность на синтетическом сервисе. | [30 методов JUnit, 16 проверок схем, обнаружены 4 из 4 внесённых дефектов](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/docs/EVIDENCE_INDEX.md) |
| **[Banking Performance Engineering Lab](https://github.com/qa-automation-engineering/banking-performance-engineering-lab)** | Производительность Java API, анализ PostgreSQL, Gatling, JMeter и диагностика JVM. | [Медиана p95: 23 → 10 мс](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/reports/results.json), по три прогона каждой версии. |

## Почему в проектах используются разные языки

| Проект | Языки и причины выбора |
|---|---|
| **QA IncidentLab** | **Java 21** — серверы, экспериментальный раннер и проверка инвариантов; **Python** — независимый пересчёт результатов по первичным наблюдениям. Toxiproxy, Testcontainers, Kafka и PostgreSQL используются в изолированных испытаниях. |
| **OrderFlow** | **Java 21** — серверная часть, модель бизнес-операций и тестовый фреймворк. Единая JVM-экосистема и строгая типизация упрощают сопровождение бизнес-правил, контрактов и интеграционных проверок. **Python** — обработка результатов и автоматические проверки качества сборки, а не основной язык автотестов. |
| **QA TestForge** | **Go** — ядро локального приложения, CLI, парсер API-описаний, генератор и встроенный веб-сервер. Такой выбор позволяет распространять инструмент в виде самостоятельного Windows-приложения без установки JVM для генерации кода. **Java 21** — язык создаваемых автотестов (REST Assured, JUnit 5/TestNG); для их сборки и запуска нужны JDK и Maven. HTML/CSS/JavaScript — интерфейс. |
| **API Access Control & Reliability Lab** | **Java 21 / Spring Boot** — синтетический API и основные интеграционные автотесты JUnit/REST Assured. Общая экосистема позволяет сопровождать бизнес-логику и проверки согласованно. **Python** — воспроизведение экспериментов, дополнительные проверки и обработка результатов. **JMeter** — контролируемые нагрузочные эксперименты. |
| **Banking Performance Lab** | **Java 21** — серверный API и нагрузочные сценарии Gatling Java DSL, позволяющие исследовать производительность JVM и PostgreSQL. **Python** — генерация данных, управление процессами, мониторинг и анализ измерений. **SQL** — анализ и оптимизация запросов к БД. |

Метка языка на GitHub зависит от объёма распознанных файлов, а не от назначения языка. Поэтому у Java-стенда со значительным объёмом вспомогательных скриптов может отображаться Python, а у QA TestForge — Go. Это не меняет основную специализацию: автоматизация тестирования Backend/API на Java.

## Техническая специализация

- **Backend-автоматизация:** Java 21, Spring Boot, REST Assured, JUnit 5, TestNG, Maven.
- **Распределённые системы:** Kafka, PostgreSQL, gRPC, согласованность данных, идемпотентность и интеграционные проверки.
- **Тестовая инфраструктура:** Testcontainers, Docker, Pact, OpenAPI, CI/CD, воспроизводимые результаты.
- **Продвинутые методы:** Toxiproxy и проверки транзакционных инвариантов подтверждены QA IncidentLab. Stateful Model-Based Testing, Property-Based Testing и jqwik — отдельное направление в разработке.
- **Собственные инженерные инструменты:** генерация автотестов, подготовка данных, диагностика и отчётность; Python и Go для вспомогательной автоматизации.

## Вклад в открытый код

Изменения направлены в официальный TestNG. На 11 декабря 2026 года оба PR открыты и ещё не приняты.

- [PR №3698](https://github.com/testng-team/testng/pull/3698) — воспроизводимые измерения производительности больших наборов тестов.
- [PR №3699](https://github.com/testng-team/testng/pull/3699) — исправление регрессии сериализации XML и тесты.

Стенды используют синтетические данные и контролируемые окружения. Результаты привязаны к проверенным версиям кода. Это портфолио инженерных проектов, а не утверждение о внедрении в промышленную эксплуатацию или работе по коммерческому контракту.
