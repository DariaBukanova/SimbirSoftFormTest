# Проект Букановой Д.А. для автотестов для формы practice-automation.com

---

## Тест-кейсы

### Позитивный тест-кейс

**Название:** Успешное заполнение формы

**Предусловие:** Открыта страница https://practice-automation.com/form-fields/

**Шаги:**
1. Заполнить поле Name: "Алиса в стране SDET"
2. Заполнить поле Password: "bimbounitazz"
3. Выбрать напитки: Milk и Coffee
4. Выбрать цвет: Yellow
5. Выбрать вариант в "Do you like automation?": Yes
6. Заполнить Email: alica@bimbo.com
7. В поле Message написать инструмент с самым длинным названием из списка Automation tools (Katalon Studio)
8. Нажать кнопку Submit

**Ожидаемый результат:** Появляется alert с текстом "Message received!"

---

### Негативный тест-кейс

**Название:** Отправка формы с пустым полем Name

**Предусловие:** Открыта страница https://practice-automation.com/form-fields/

**Шаги:**
1. Оставить поле Name пустым
2. Заполнить все остальные поля корректными данными:
    - Password: "bimbounitazz"
    - Напитки: Milk и Coffee
    - Цвет: Yellow
    - Do you like automation?: Yes
    - Email: alica@bimbo.com
    - Message: Katalon Studio
3. Нажать кнопку Submit

**Ожидаемый результат:**
- Alert с текстом "Message received!" НЕ появляется
- Форма не отправляется

---

## Скриншоты
Скриншоты allure представлены в папке screenshots в корне проекта.

---

## Технологии
- Java 17
- Selenium WebDriver 4.15.0
- TestNG 7.8.0
- WebDriverManager 5.6.2
- Allure 2.25.0

---

## Запуск тестов

### Через Maven
```bash
mvn clean test allure:serve