package br.com.reactiveapi.controller;

import br.com.reactiveapi.model.Pokemon;
import br.com.reactiveapi.service.IPokemonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class PokemonController {

    private IPokemonService pokemonService;

    public PokemonController(IPokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/consultar/{nomePokemon}")
    public ResponseEntity<Pokemon> consultarPokemon(@PathVariable String nomePokemon) {
        return ResponseEntity.ok(pokemonService.consultarPorNomePokemon(nomePokemon));
    }

    @GetMapping("/solicitar/{nomePokemon}")
    public Mono<ResponseEntity<String>> solicitarPokemon(@PathVariable String nomePokemon) {
        pokemonService.realizarAutorizacaoAPIExterna(nomePokemon);
        return Mono.just(ResponseEntity.accepted().body(nomePokemon));
    }

}
