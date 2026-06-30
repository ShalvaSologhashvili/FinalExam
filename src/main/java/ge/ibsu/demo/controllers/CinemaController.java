package ge.ibsu.demo.controllers;

import ge.ibsu.demo.dto.AddCinema;
import ge.ibsu.demo.entities.Cinema;
import ge.ibsu.demo.services.CinemaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cinemas")
public class CinemaController {

    private final CinemaService cinemaService;

    public CinemaController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    // Create Cinema (ADMIN only)
    @PostMapping
    @PreAuthorize("hasAuthority('cinema:write')")
    public ResponseEntity<Cinema> create(@Valid @RequestBody AddCinema dto) {
        Cinema saved = cinemaService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Get All Cinemas with pagination and sorting (USER and ADMIN)
    @GetMapping
    @PreAuthorize("hasAuthority('cinema:read')")
    public Page<Cinema> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return cinemaService.getAll(page, size, sortBy, direction);
    }

    // Get Cinema by ID (USER and ADMIN)
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('cinema:read')")
    public Cinema getById(@PathVariable Long id) {
        return cinemaService.getById(id);
    }

    // Update Cinema (ADMIN only)
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('cinema:write')")
    public Cinema update(@PathVariable Long id, @Valid @RequestBody AddCinema dto) {
        return cinemaService.update(id, dto);
    }

    // Delete Cinema (ADMIN only)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('cinema:write')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cinemaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
