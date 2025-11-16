package br.com.andressalocatelli.aula.dto;

import java.io.Serializable;
import java.time.Instant;

import br.com.andressalocatelli.aula.entities.Category;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long id;
	private String name;
	
	@Setter(AccessLevel.NONE)
	private Instant createdAt;
	
	private Instant updatedAt;
	
	public CategoryDTO(Category entity) {
		this.id = entity.getId();
		this.name = entity.getName();
		this.updatedAt = entity.getUpdatedAt();
		this.createdAt = entity.getCreatedAt();
	}
	
}
