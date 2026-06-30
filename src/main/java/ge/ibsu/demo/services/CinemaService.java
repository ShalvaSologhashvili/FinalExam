package ge.ibsu.demo.services;

import ge.ibsu.demo.dto.AddCinema;
import ge.ibsu.demo.entities.Cinema;
import ge.ibsu.demo.repositories.CinemaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CinemaService {

    private final CinemaRepository cinemaRepository;

    public CinemaService(CinemaRepository cinemaRepository) {
        this.cinemaRepository = cinemaRepository;
    }

    public Cinema create(AddCinema dto) {
        Cinema c = new Cinema();
        c.setName(dto.getName());
        c.setAddress(dto.getAddress());
        c.setCity(dto.getCity());
        return cinemaRepository.save(c);
    }

    public Page<Cinema> getAll(int page, int size, String sortBy, String direction) {
        // constrain sorting to name or createdAt
        String sortProperty = ("name".equalsIgnoreCase(sortBy) || "createdAt".equalsIgnoreCase(sortBy)) ? sortBy : "name";
        Sort sort = Sort.by("desc".equalsIgnoreCase(direction) ? Sort.Direction.DESC : Sort.Direction.ASC, sortProperty);
        Pageable pageable = PageRequest.of(Math.max(page - 1, 0), Math.max(size, 1), sort);
        return cinemaRepository.findAll(pageable);
    }

    public Cinema getById(Long id) throws ResourceNotFoundException {
        return cinemaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CINEMA_NOT_FOUND"));
    }

    public Cinema update(Long id, AddCinema dto) throws ResourceNotFoundException {
        Cinema existing = getById(id);
        existing.setName(dto.getName());
        existing.setAddress(dto.getAddress());
        existing.setCity(dto.getCity());
        return cinemaRepository.save(existing);
    }

    public void delete(Long id) throws ResourceNotFoundException {
        Cinema existing = getById(id);
        cinemaRepository.delete(existing);
    }
}
