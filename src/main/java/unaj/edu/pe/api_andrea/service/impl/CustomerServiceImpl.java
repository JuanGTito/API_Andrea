package unaj.edu.pe.api_andrea.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import unaj.edu.pe.api_andrea.dto.CustomerDto;
import unaj.edu.pe.api_andrea.entity.Customer;
import unaj.edu.pe.api_andrea.repository.CustomerRepository;
import unaj.edu.pe.api_andrea.service.CustomerService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;

    @Override
    public List<CustomerDto> findAll() {
        return repository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public CustomerDto findById(Long id) {
        Customer c = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado: " + id));
        return toDto(c);
    }

    @Override
    public CustomerDto create(CustomerDto dto) {
        Customer c = toEntity(dto);
        return toDto(repository.save(c));
    }

    @Override
    public CustomerDto update(Long id, CustomerDto dto) {
        Customer c = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado: " + id));
        c.setNombre(dto.getNombre());
        c.setApellido(dto.getApellido());
        c.setEdad(dto.getEdad());
        c.setCorreo(dto.getCorreo());
        c.setCelular(dto.getCelular());
        return toDto(repository.save(c));
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id))
            throw new RuntimeException("Cliente no encontrado: " + id);
        repository.deleteById(id);
    }

    // ── Mappers manuales (sin dependencias extra) ────────────
    private CustomerDto toDto(Customer c) {
        CustomerDto dto = new CustomerDto();
        dto.setId(c.getId());
        dto.setNombre(c.getNombre());
        dto.setApellido(c.getApellido());
        dto.setEdad(c.getEdad());
        dto.setCorreo(c.getCorreo());
        dto.setCelular(c.getCelular());
        return dto;
    }

    private Customer toEntity(CustomerDto dto) {
        Customer c = new Customer();
        c.setNombre(dto.getNombre());
        c.setApellido(dto.getApellido());
        c.setEdad(dto.getEdad());
        c.setCorreo(dto.getCorreo());
        c.setCelular(dto.getCelular());
        return c;
    }
}