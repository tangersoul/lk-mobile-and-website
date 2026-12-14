package kg.web.personal.account.services;

import java.math.BigDecimal;
import java.util.Objects;

public class MobileService {

    private final Long id;
    private final String name;
    private final BigDecimal price;
    private boolean active;

    public MobileService(Long id, String name, BigDecimal price) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.price = Objects.requireNonNull(price);

        if (name.isBlank()) {
            throw new IllegalArgumentException("Название услуги не может быть пустым");
        }

        if (price.signum() < 0) {
            throw new IllegalArgumentException("Стоимость не может быть отрицательной");
        }

        this.active = false;
    }

    public void activate() {
        active = true;
    }

    public void deactivate() {
        active = false;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public boolean isActive() {
        return active;
    }
}