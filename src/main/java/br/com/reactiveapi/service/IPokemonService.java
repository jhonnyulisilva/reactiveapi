package br.com.reactiveapi.service;

import br.com.reactiveapi.model.Pokemon;

public interface IPokemonService {

    public void realizarAutorizacaoAPIExterna(String nomePokemon);
    public Pokemon consultarPorNomePokemon(String nomePokemon);

}
