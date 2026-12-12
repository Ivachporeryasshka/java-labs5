# Лабораторная работа №5 — Stream API, Gson и Lombok

**ФИО:** Найденов Иван Максимович
**Группа:** КБ-251

## Сборка и запуск
    mvn clean package
    java -jar target/java-labs5-1.0-SNAPSHOT.jar

## Описание
- `books.json` читается через Gson из `src/main/resources`
- `Book`, `Visitor`, `SmsMessage` — Lombok `@Data` / `@AllArgsConstructor`
- Все 6 заданий выполнены через Stream API

## Примечание
Собрано через maven-shade-plugin в fat JAR.