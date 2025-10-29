# Мини-бэкенд для управления книгами


- CRUD-роуты:
    - `GET /api/books` — список всех книг
    - `GET /api/books/{id}` — получить книгу по id
    - `POST /api/books` — создать книгу
    - `PUT /api/books/{id}` — обновить книгу
    - `DELETE /api/books/{id}` — удалить книгу


## 🚀 Запуск
Для запуска выполните команду:

`mvn spring-boot:run`

После запуска:
API будет доступно на http://localhost:8080/api/books

H2 консоль доступна на http://localhost:8080/h2-console

База данных: `jdbc:h2:mem:testdb`, пользователь: `sa`, пароль: `password`

## 🤑 Демонстрация работы в Postman

`GET /api/books` — список всех книг
![getAll](./images/getAll.png)

`GET /api/books/{id}` — получить книгу по id
![get](./images/get.png)

`POST /api/books` — создать книгу
![post](./images/post.png)

`PUT /api/books/{id}` — обновить книгу
![put](./images/put.png)

`DELETE /api/books/{id}` — удалить книгу
![delete](./images/delete.png)
