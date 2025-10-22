# Hotel Booking Platform

## Запуск проекта
Запустите через класс `HotelManagementServiceApplication`.

## Доступ к базе H2
Только для проверки данных: [H2 Console](http://localhost:8081/h2-console)

- **JDBC URL:** `jdbc:h2:mem:testdb`  
- **User:** `sa`  
- **Password:** оставьте пустым

---

## Поддерживаемые эндпойнты

### Отели
- `GET /hotels` — список всех отелей  
- `GET /hotels/{id}` — получить отель по ID  
- `POST /hotels` — создать новый отель  
- `PUT /hotels/{id}` — обновить отель  
- `DELETE /hotels/{id}` — удалить отель  
- `GET /hotels/{id}/rooms` — получить комнаты конкретного отеля  

### Комнаты
- `GET /rooms` — список всех комнат  
- `GET /rooms/available` — список только доступных комнат  
- `GET /rooms/{id}` — получить комнату по ID  
- `POST /rooms` — создать новую комнату  
- `PUT /rooms/{id}` — обновить комнату  
- `DELETE /rooms/{id}` — удалить комнату  

---

## Как протестировать
- Используйте Postman или любой другой HTTP-клиент для отправки запросов на эндпойнты.  
- В базе уже есть тестовый отель **Grand Hotel** с комнатами:
  - `101` (STANDARD)  
  - `102` (DELUXE)  
- Все CRUD-операции можно проверить на этих данных.
