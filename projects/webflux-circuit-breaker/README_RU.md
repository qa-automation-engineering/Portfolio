# Когда HTTP 200 считается отказом в WebFlux и Resilience4j

Во время технического обслуживания платёжный API возвращает HTTP 200. В обоих экспериментах вызывающий код получает одно и то же исключение. От порядка операторов Reactor зависит, что запишет Circuit Breaker.

[English](README.md) · [Опубликованный ответ в Spring Office Hours](https://github.com/spring-office-hours/www/discussions/6#discussioncomment-20335991)

| Где клиент проверяет тело ответа | Что получает вызывающий код | Что записывает Circuit Breaker |
| --- | --- | --- |
| Перед `CircuitBreakerOperator` | `Maintenance` | Один неуспешный вызов |
| После `CircuitBreakerOperator` | `Maintenance` | Один успешный вызов |

Проверку формата поставщика удобно выполнять сразу после декодирования ответа WebClient. В этом примере `LIMIT_EXCEEDED` означает, что сервис проверил лимит и отклонил платёж. Клиент получает причину отказа, а Circuit Breaker учитывает вызов как подтверждение доступности сервиса. Если несколько методов используют один контракт поставщика, проверку можно вынести в общий компонент. [Тест платёжного клиента](PaymentBoundaryTest.java) · [Исходный пример автора](https://github.com/Vicente-MD/jev-resilience/pull/7)

**Проверка восстановления.** Платёжный сервис продолжал сообщать об обслуживании, а детектор был недоступен. В режиме fail-open два контрольных ответа прошли без проверки, после чего Circuit Breaker перешёл из `HALF_OPEN` в `CLOSED`. При отключённом fail-open и исключении `SemanticEvaluationException` из статистики после двух вызовов он остался в `HALF_OPEN`. Переход в `HALF_OPEN` в тесте выполняется явно. [Тест восстановления](RecoveryReviewTest.java) · [Дополнительные проверки и тестовые данные](IndependentReviewTest.java)

## Как повторить

Понадобятся JDK 21, Maven и Git Bash или POSIX-совместимая оболочка. Выполните команды из пустой папки. Тесты работают на локальных ответах без ключей API. Команда checkout фиксирует [версию Semantic Resilience 0.2.0](https://github.com/Vicente-MD/jev-resilience/tree/154ecc1ee456aab7320d45ed403722a0da8a4625).

```bash
git clone --depth 1 https://github.com/qa-automation-engineering/Portfolio.git
git clone https://github.com/Vicente-MD/jev-resilience.git
cd jev-resilience
git checkout --detach 154ecc1ee456aab7320d45ed403722a0da8a4625
cp ../Portfolio/projects/webflux-circuit-breaker/*Test.java src/test/java/ai/jev/resilience/
mvn -B -Dtest=PaymentBoundaryTest test
mvn -B -Dtest=IndependentReviewTest,RecoveryReviewTest test
```

При чистой сборке прошёл 61 тест (51 исходный и 10 добавленных). На отдельной копии проекта прошли все 3 теста платёжного клиента. [Результаты двух прогонов Maven](RUNS.txt) · [Английский ответ с полным примером Java](DISCUSSION_REPLY_EN.md)
