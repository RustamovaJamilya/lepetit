package com.lepetit.service;

import com.lepetit.model.*;
import com.lepetit.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository    orderRepo;
    private final ProductRepository  productRepo;
    private final AddonRepository    addonRepo;
    private final OrderItemRepository itemRepo;

    public List<Order> getAll()    { return orderRepo.findAll(); }
    public Order getById(Long id)  { return orderRepo.findById(id).orElseThrow(); }

    public Order create(Order order) {
        BigDecimal total = BigDecimal.ZERO;

        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                Product product = productRepo.findById(item.getProduct().getId())
                        .orElseThrow(() -> new RuntimeException("Продукт не найден"));
                item.setProduct(product);

                BigDecimal itemTotal = product.getPrice();

                if (item.getAddonIds() != null && !item.getAddonIds().isBlank()) {
                    for (String idStr : item.getAddonIds().split(",")) {
                        try {
                            Long addonId = Long.parseLong(idStr.trim());
                            addonRepo.findById(addonId).ifPresent(addon ->
                                item.setItemPrice(itemTotal.add(addon.getExtraPrice()))
                            );
                            Addon addon = addonRepo.findById(addonId).orElse(null);
                            if (addon != null) itemTotal.add(addon.getExtraPrice());
                        } catch (NumberFormatException ignored) {}
                    }
                }

                int qty = item.getQuantity() != null ? item.getQuantity() : 1;
                BigDecimal linePrice = itemTotal.multiply(BigDecimal.valueOf(qty));
                item.setItemPrice(linePrice);
                item.setOrder(order);
                total = total.add(linePrice);
            }
        }

        order.setTotalPrice(total);
        return orderRepo.save(order);
    }

    public Order updateStatus(Long id, Order.OrderStatus status) {
        Order o = getById(id);
        o.setStatus(status);
        return orderRepo.save(o);
    }

    public void delete(Long id) { orderRepo.deleteById(id); }
}
