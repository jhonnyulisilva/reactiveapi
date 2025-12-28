package br.com.reactiveapi.repository;

import br.com.reactiveapi.model.Pokemon;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface PokemonRepository extends ListCrudRepository<Pokemon, Integer> {

    Optional<Pokemon> findByNome(String name);

}
