package kg.web.personal.account.authentication.controllers;

import org.springframework.web.bind.annotation.*;

public class ServicesController {
    @GetMapping
    public ServicesResponse getServices(@RequestHeader("Accept-Language") String language) {
        return servicesService.getServices(language);
    }

    @PostMapping("/{serviceId}")
    public ServiceConnectionResponse enableService(@PathVariable Long serviceId,
                                                   @RequestHeader("Accept-Language") String language) {
        return servicesService.enableService(serviceId, language);
    }

    @DeleteMapping("/{serviceId}")
    public ServiceDisconnectionResponse disableService(@PathVariable Long serviceId,
                                                       @RequestHeader("Accept-Language") String language) {
        return servicesService.disableService(serviceId, language);
    }
}
