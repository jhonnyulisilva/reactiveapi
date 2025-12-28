package br.com.reactiveapi.service.impl;

import br.com.reactiveapi.model.Pokemon;
import br.com.reactiveapi.repository.PokemonRepository;
import br.com.reactiveapi.service.IPokemonService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class PokemonServiceImpl implements IPokemonService {

    private PokemonRepository pokemonRepository;
    private WebClient webClient;

    public PokemonServiceImpl(PokemonRepository pokemonRepository, WebClient webClient) {
        this.pokemonRepository = pokemonRepository;
        this.webClient = webClient;
    }

    @Override
    public void realizarAutorizacaoAPIExterna(String nomePokemon) {
        webClient.get()
                .uri("https://pokeapi.co/api/v2/pokemon/" + nomePokemon)
                .retrieve()
                .bodyToFlux(String.class)
                .doOnNext((resposta) -> {
                    System.out.println("DEBUG - Solicitacao atendida pela API Externa.");
                    Pokemon pokemon = new Pokemon();
                    pokemon.setNome(nomePokemon);
                    pokemon.setExtraInfo(resposta);
                    pokemonRepository.save(pokemon);
                })
                .doOnError((erro) -> {
                    System.out.println("Erro " + erro.getMessage());
                })
                .subscribe();
    }

    @Override
    public Pokemon consultarPorNomePokemon(String nomePokemon) {
        return pokemonRepository.findByNome(nomePokemon)
                .orElse(null);
    }
}
