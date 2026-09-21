package org.tech.entity.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Category {
    GROCERIES("Продукты"),
    CAFE_AND_RESTAURANTS("Кафе и рестораны"),
    HOUSING("Жилье и коммуналка"),
    TRANSPORT("Транспорт и авто"),
    HEALTH_AND_MEDICINE("Здоровье и аптеки"),
    ENTERTAINMENT("Развлечения и досуг"),
    SHOPPING("Одежда и покупки"),
    SUBSCRIPTIONS("Подписки и сервисы"),
    EDUCATION("Образование"),
    BEAUTY("Красота и уход"),
    GIFTS("Подарки"),
    TRAVEL("Путешествия"),
    OTHER("Другое");

    private final String displayName;
}