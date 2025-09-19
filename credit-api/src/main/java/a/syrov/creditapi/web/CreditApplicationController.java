package a.syrov.creditapi.web;

import a.syrov.creditapi.service.CreditApplicationService;
import a.syrov.creditapi.web.dto.CreditApplicationRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
public class CreditApplicationController {

    private final CreditApplicationService service;

    public CreditApplicationController(CreditApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Long> createApplication(@RequestBody CreditApplicationRequest request) {
        Long id = service.createApplication(request);
        return ResponseEntity.ok(id);
    }

    @GetMapping("/{id}/status")
    public ResponseEntity<String> getStatus(@PathVariable Long id) {
        String status = service.getStatus(id);
        return ResponseEntity.ok(status);
    }
}
