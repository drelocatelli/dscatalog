package br.com.andressalocatelli.aula.config;

import java.util.Set;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

	@Bean
	public ModelMapper modelMapper() {
		ModelMapper mapper = new ModelMapper();
		mapper.getConfiguration().setSkipNullEnabled(true);
		
		return mapper;
	}
	
	/**
     * Método para criar um ModelMapper dinâmico, ignorando os campos passados
     */
    public ModelMapper createMapper(Set<String> camposIgnorados) {
        ModelMapper mapper = new ModelMapper();

        // Não sobrescreve valores null
        mapper.getConfiguration().setSkipNullEnabled(true);

        // Ignora qualquer campo presente na lista camposIgnorados
        mapper.getConfiguration().setPropertyCondition(context -> {
            if (context.getMapping() == null) return true;

            String field = context.getMapping().getLastDestinationProperty().getName();
            return !camposIgnorados.contains(field);
        });

        return mapper;
    }
}
