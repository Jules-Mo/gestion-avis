package fr.eni.avis.controller;

import fr.eni.avis.dto.avis.AvisResponse;
import fr.eni.avis.dto.avis.CreateAvisRequest;
import fr.eni.avis.dto.avis.UpdateAvisRequest;
import fr.eni.avis.bll.impl.AvisServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/avis")
@RequiredArgsConstructor
public class AvisController {

    private final AvisServiceImpl avisService;

    @PostMapping
    public AvisResponse create(
            @Valid @RequestBody CreateAvisRequest request
    ) {
        return avisService.create(request);
    }

    @GetMapping("/{id}")
    public AvisResponse getById(@PathVariable String id) {
        return avisService.getById(id);
    }

    @GetMapping
    public List<AvisResponse> getAll() {
        return avisService.getAll();
    }

    @PutMapping("/{id}")
    public AvisResponse update(
            @PathVariable String id,
            @Valid @RequestBody UpdateAvisRequest request
    ) {
        return avisService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        avisService.delete(id);
    }
}