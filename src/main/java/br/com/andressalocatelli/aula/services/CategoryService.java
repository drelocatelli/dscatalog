package br.com.andressalocatelli.aula.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.andressalocatelli.aula.dto.CategoryDTO;
import br.com.andressalocatelli.aula.entities.Category;
import br.com.andressalocatelli.aula.repositories.CategoryRepository;
import br.com.andressalocatelli.aula.services.exceptions.EntityNotFoundException;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepository repository;
	
	@Autowired
	private ModelMapper mapper;
	
	private void checkIsUnique(String name) {
		Optional<Category> categoryFound = repository.findByName(name);
		
		if(categoryFound.isPresent()) {
			throw new DataIntegrityViolationException("Categoria já existe: " + categoryFound.get().getName() + " ID: " + categoryFound.get().getId());
		}
	}
	
	@Transactional(readOnly = true)
	public List<CategoryDTO> findAll() {
		List<Category> list = repository.findAll();
		List<CategoryDTO> listDto = list.stream().map(el -> new CategoryDTO(el)).collect(Collectors.toList());
		return listDto;
	}
	
	@Transactional(readOnly = true)
	public CategoryDTO findById(Long id) {
		Optional<Category> category = repository.findById(id);
		Category entity = category.orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada"));
		return new CategoryDTO(entity);
	}

	@Transactional
	public CategoryDTO insert(CategoryDTO dto) {
		Category entity = mapper.map(dto, Category.class);
		
		checkIsUnique(dto.getName());
		
		entity = repository.save(entity);
		return new CategoryDTO(entity);
	}
	
	@Transactional
	public CategoryDTO update(Long id, CategoryDTO dto) {
		Category entity = repository.getReferenceById(id);
		
		checkIsUnique(dto.getName());
		
		mapper.map(dto, entity);

		entity = repository.save(entity);
		return new CategoryDTO(entity);
	}
	
	@Transactional
	public void delete(Long id) {
		if(!repository.existsById(id)) {
			throw new EntityNotFoundException("Categoria não encontrada");
		}
		
		repository.deleteById(id);
	}
	
}
