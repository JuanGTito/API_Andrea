package unaj.edu.pe.api_andrea.service;

import unaj.edu.pe.api_andrea.dto.CustomerDto;
import java.util.List;

public interface CustomerService {
    List<CustomerDto> findAll();
    CustomerDto findById(Long id);
    CustomerDto create(CustomerDto dto);
    CustomerDto update(Long id, CustomerDto dto);
    void delete(Long id);
}