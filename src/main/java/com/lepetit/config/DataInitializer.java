package com.lepetit.config;

import com.lepetit.model.*;
import com.lepetit.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepo;
    private final ProductRepository  productRepo;
    private final AddonRepository    addonRepo;

    @Override
    public void run(String... args) {
        if (productRepo.count() > 0) {
            System.out.println("☕ БД уже заполнена (" + productRepo.count() + " продуктов).");
            return;
        }

        System.out.println("☕ Заполняем базу данных Le Petit Café...");

        Category coffee   = cat("Кофе",    "Авторские кофейные напитки", "☕");
        Category tea      = cat("Чай",     "Ароматные чаи и матча",     "🍵");
        Category desserts = cat("Десерты", "Выпечка и сладости",        "🥐");

        prod("Эспрессо",   "Классический концентрированный эспрессо",             800,  "30 мл",  "☕", coffee);
        prod("Американо",  "Эспрессо с горячей водой — мягкий и ароматный",       900,  "200 мл", "🖤", coffee);
        prod("Латте",      "Эспрессо с нежной молочной пенкой",                  1200, "200 мл", "🤍", coffee);
        prod("Капучино",   "Классический капучино с воздушной пенкой",            1350, "200 мл", "🫧", coffee);
        prod("Раф кофе",   "Нежный сливочный раф — наш фирменный напиток",       1500, "200 мл", "🌿", coffee);

        prod("Чёрный чай",       "Крепкий ароматный чёрный чай",                  900,  "400 мл", "🫖", tea);
        prod("Зелёный чай",      "Лёгкий освежающий зелёный чай",                 900,  "400 мл", "🌿", tea);
        prod("Чай с бергамотом", "Классический Earl Grey с нотками бергамота",   1000, "400 мл", "🍋", tea);
        prod("Матча",            "Японский матча латте — модный и полезный",      1500, "200 мл", "💚", tea);

        prod("Круассан",           "Хрустящий слоёный круассан",                     600,  "1 шт",  "🥐", desserts);
        prod("Маффин",             "Нежный маффин с шоколадными каплями",             700,  "1 шт",  "🧁", desserts);
        prod("Эклер ванильный",    "Классический эклер с ванильным кремом",           700,  "100 г", "☁️", desserts);
        prod("Чизкейк",            "Нежный чизкейк на песочной основе",              1500, "100 г", "🧀", desserts);
        prod("Тирамису",           "Итальянское тирамису с маскарпоне",              1600, "120 г", "☕", desserts);
        prod("Наполеон",           "Слоёный торт с заварным кремом",                 1400, "120 г", "👑", desserts);
        prod("Вупи пай",           "Шоколадное пирожное-сэндвич с кремом",           1000, "100 г", "🍫", desserts);
        prod("Брауни",             "Насыщенный шоколадный брауни",                   1200, "100 г", "🍫", desserts);
        prod("Чизкейк с ягодами",  "Чизкейк с топпингом из свежих ягод",            1600, "120 г", "🍓", desserts);
        prod("Моти манго",         "Японское моти с манговой начинкой",               800,  "1 шт",  "🥭", desserts);
        prod("Моти ягодный",       "Японское моти с ягодной начинкой",                700,  "1 шт",  "🫐", desserts);

        addon("Коровье молоко",    "milk",  0);
        addon("Овсяное молоко",    "milk",  300);
        addon("Миндальное молоко", "milk",  400);
        addon("Соевое молоко",     "milk",  300);

        addon("Сироп ваниль",       "syrup", 200);
        addon("Сироп карамель",     "syrup", 200);
        addon("Сироп лесной орех",  "syrup", 250);

        System.out.println("✅ Добавлено " + productRepo.count() + " позиций меню + " + addonRepo.count() + " аддонов!");
    }

    private Category cat(String name, String desc, String emoji) {
        Category c = new Category();
        c.setName(name); c.setDescription(desc); c.setEmoji(emoji);
        return categoryRepo.save(c);
    }

    private void prod(String name, String desc, int price, String volume, String emoji, Category cat) {
        Product p = new Product();
        p.setName(name); p.setDescription(desc);
        p.setPrice(BigDecimal.valueOf(price));
        p.setVolume(volume); p.setEmoji(emoji);
        p.setCategory(cat); p.setAvailable(true);
        productRepo.save(p);
    }

    private void addon(String name, String type, int extra) {
        Addon a = new Addon();
        a.setName(name); a.setType(type);
        a.setExtraPrice(BigDecimal.valueOf(extra));
        addonRepo.save(a);
    }
}
