# Портфолио QA Automation & Performance

Автоматизация API и браузерных сценариев, воспроизводимые нагрузочные эксперименты, диагностика баз данных и проверка надёжности.

[English](README.md) · [Профиль](https://github.com/qa-automation-engineering) · [Навыки и доказательства](skills/evidence-matrix.md) · [Сертификат](Certificates/README.md)

## Нагрузка и диагностика

| Проект | Направление | Подтверждённый результат |
|---|---|---|
| **[LoadTrace QA](projects/loadtrace-qa.md)** · [демо](https://qa-automation-engineering.github.io/loadtrace-qa/) | Приложение на Go: нагрузка, живые отчёты, пороги CI и оценка LLM | Встроенный SQLite-стенд: p99 **3 001 → 122 мс** |
| **[Banking Performance Lab](projects/banking-performance.md)** | Gatling/JMeter, SQL-оптимизация и диагностика JVM | По три прогона каждой версии: медиана p95 **23 → 10 мс**; 30-минутный soak |

## API и браузерные сценарии

| Проект | Направление | Подтверждённый результат |
|---|---|---|
| **[Banking E2E Automation](projects/banking-e2e.md)** | Роли, UI/API/БД и BDD на синтетическом ипотечном приложении | **122 уникальных сценария / 244 исполнения** в CI |
| **[API Access Control & Reliability Lab](projects/api-access-control.md)** | Жизненный цикл ключей, изоляция клиентов, квоты и отказ БД | **30 методов JUnit, 16 проверок схем, обнаружены 4 из 4 внесённых дефектов** |
| **[Avito API Automation](projects/avito-api.md)** | API-вариант открытого тестового задания, независимость тестов и диагностика | **16 сценариев / 40 исполнений** в полном API-прогоне |

В карточке каждого проекта есть исходники, запуск, результаты и ограничения. Лабораторные проекты используют синтетические данные; задание Avito выполнено самостоятельно по открытой постановке.

[Шаблон карточки](templates/project-card.md) · [Шаблон README](templates/project-readme.md).
