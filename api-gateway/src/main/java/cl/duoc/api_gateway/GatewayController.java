package cl.duoc.api_gateway;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@RestController
public class GatewayController {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final Map<String, String> ROUTES = Map.of(
            "clientes",  "http://localhost:8091",
            "reservas",  "http://localhost:8094",
            "pagos",     "http://localhost:8082",
            "productos", "http://localhost:8095",
            "pedidos",   "http://localhost:8061",
            "empleados", "http://localhost:8064",
            "envios",    "http://localhost:8088"
    );

    @RequestMapping("/api/v1/{service}/**")
    public ResponseEntity<String> route(
            @PathVariable String service,
            HttpServletRequest request,
            @RequestBody(required = false) String body) {

        String baseUrl = ROUTES.get(service);
        if (baseUrl == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Servicio no encontrado: " + service);
        }

        String targetUrl = baseUrl + "/api/v1/" + service;
        String uri = request.getRequestURI();
        String afterService = uri.substring(("/api/v1/" + service).length());
        targetUrl = baseUrl + "/api/v1/" + service + afterService;
        String query = request.getQueryString();
        if (query != null) targetUrl += "?" + query;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(body, headers);
        HttpMethod method = HttpMethod.valueOf(request.getMethod());

        return restTemplate.exchange(targetUrl, method, entity, String.class);
    }
}