package kg.web.personal.account.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MobileServiceManager {

    private final List<MobileService> services = new ArrayList<>();

    public void addService(MobileService service) {
        Objects.requireNonNull(service);

        if (findService(service.getId()) != null) {
            throw new IllegalArgumentException("Услуга уже существует");
        }

        services.add(service);
    }

    public boolean connectService(Long serviceId) {
        MobileService service = findService(serviceId);

        if (service == null || service.isActive()) {
            return false;
        }

        service.activate();
        return true;
    }

    public boolean disconnectService(Long serviceId) {
        MobileService service = findService(serviceId);

        if (service == null || !service.isActive()) {
            return false;
        }

        service.deactivate();
        return true;
    }

    public List<MobileService> getAllServices() {
        return List.copyOf(services);
    }

    public List<MobileService> getActiveServices() {
        return services.stream()
                .filter(MobileService::isActive)
                .toList();
    }

    private MobileService findService(Long serviceId) {
        return services.stream()
                .filter(service -> service.getId().equals(serviceId))
                .findFirst()
                .orElse(null);
    }
}