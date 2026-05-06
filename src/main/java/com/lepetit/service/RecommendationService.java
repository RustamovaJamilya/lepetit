package com.lepetit.service;

import com.lepetit.model.CustomerForm;
import com.lepetit.repository.CustomerFormRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final CustomerFormRepository repo;

    public CustomerForm recommend(CustomerForm form) {
        String allergy  = low(form.getAllergies());
        String flavor   = low(form.getFlavorPreference());
        String occasion = low(form.getOccasion());
        String milk     = low(form.getMilkPreference());
        String syrup    = low(form.getSyrupPreference());

        String drink; String dessert; String explanation;

        if (allergy.contains("кофеин") || allergy.contains("кофе")) {
            if (flavor.contains("зелен") || flavor.contains("матча")) {
                drink = "Матча 💚";
            } else {
                drink = "Зелёный чай 🌿";
            }
        } else if (flavor.contains("нежн") || flavor.contains("сливочн") || flavor.contains("мягк")) {
            drink = milk.contains("овс") || milk.contains("миндал")
                    ? "Раф кофе с " + form.getMilkPreference() + " 🌿"
                    : "Латте 🤍";
        } else if (flavor.contains("горьк") || flavor.contains("крепк") || flavor.contains("насыщ")) {
            drink = "Американо 🖤";
        } else if (flavor.contains("чай") || flavor.contains("травян") || flavor.contains("бергам")) {
            drink = "Чай с бергамотом 🍋";
        } else if (occasion.contains("рождения") || occasion.contains("праздник")) {
            drink = "Раф кофе 🌿";
        } else {
            drink = "Капучино 🫧";
        }

        if (!syrup.isBlank() && !syrup.equals("нет")) {
            drink += " + сироп " + form.getSyrupPreference();
        }

        if (allergy.contains("глютен") || allergy.contains("пшениц")) {
            dessert = "Моти манго 🥭";
        } else if (allergy.contains("молоко") || allergy.contains("лактоз")) {
            dessert = "Брауни 🍫";
        } else if (occasion.contains("рождения")) {
            dessert = "Чизкейк с ягодами 🍓";
        } else if (occasion.contains("свидание") || occasion.contains("романтик")) {
            dessert = "Тирамису ☕";
        } else if (flavor.contains("шоколад")) {
            dessert = "Брауни 🍫";
        } else if (flavor.contains("лёгк") || flavor.contains("воздушн") || flavor.contains("нежн")) {
            dessert = "Маффин 🧁";
        } else if (flavor.contains("слоён") || flavor.contains("хрустящ")) {
            dessert = "Круассан 🥐";
        } else {
            dessert = "Эклер ванильный ☁️";
        }

        explanation = buildExplanation(form, drink, dessert);

        form.setRecommendedDrink(drink);
        form.setRecommendedDessert(dessert);
        form.setAiExplanation(explanation);
        return repo.save(form);
    }

    private String buildExplanation(CustomerForm f, String drink, String dessert) {
        StringBuilder sb = new StringBuilder("Привет");
        if (f.getCustomerName() != null && !f.getCustomerName().isBlank()) {
            sb.append(", ").append(f.getCustomerName()).append("!");
        } else {
            sb.append("!");
        }
        sb.append(" ☕ Специально для тебя я подобрал идеальную пару: ");
        sb.append(drink).append(" и ").append(dessert).append(". ");

        String occasion = low(f.getOccasion());
        if (occasion.contains("рождения")) {
            sb.append("В день рождения это будет особенно уютно и вкусно! 🎂");
        } else if (occasion.contains("свидание")) {
            sb.append("Романтичный вечер станет ещё приятнее с этим сочетанием 🌸");
        } else if (occasion.contains("учёба") || occasion.contains("работа")) {
            sb.append("Отличный заряд для продуктивного дня! 📚");
        } else {
            sb.append("Уверен, тебе понравится — приятного кофебрейка в Le Petit Café! 🤎");
        }
        return sb.toString();
    }

    public List<CustomerForm> getAll() { return repo.findAll(); }

    private String low(String s) { return s == null ? "" : s.toLowerCase(); }
}
