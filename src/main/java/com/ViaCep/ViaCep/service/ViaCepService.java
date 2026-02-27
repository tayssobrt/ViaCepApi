package com.ViaCep.ViaCep.service;

import com.ViaCep.ViaCep.dto.EnderecoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class ViaCepService {

    private static final String VIA_CEP_URL = "https://viacep.com.br/ws/{cep}/json/";

    @Autowired
    private RestTemplate restTemplate;

    public EnderecoDTO buscarPorCep(String cep) {

        String cepLimpo = cep.replaceAll("[^0-9]", "");

        if (cepLimpo.length() != 8) {
            throw new IllegalArgumentException("CEP INVALIDO");
        }

        try {
            ResponseEntity<EnderecoDTO> response = restTemplate.getForEntity(
                    VIA_CEP_URL, EnderecoDTO.class, cepLimpo
            );

            EnderecoDTO enderecoDTO = response.getBody();

            if (enderecoDTO == null || enderecoDTO.isErro()) {
                throw new RuntimeException("CEP NÃO ENCONTRADO");
            }

            return enderecoDTO;

            } catch (HttpClientErrorException | HttpServerErrorException e){
                throw new RuntimeException("Erro ao consultar ViaCEP: " + e.getStatusCode());
            }
        }

    }
