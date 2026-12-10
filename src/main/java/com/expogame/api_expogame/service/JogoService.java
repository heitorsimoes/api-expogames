package com.expogame.api_expogame.service;
//package com.expogame.api_expogame.repository;

import org.springframework.stereotype.Service;

import com.expogame.api_expogame.client.RawgClient;
import com.expogame.api_expogame.dto.RawgJogoDTO;

@Service 
public class JogoService {
    
    //private final JogoRepository jogoRepository;
    private final RawgClient rawgClient;
    public JogoService( /*JogoRepository jogoRepository,*/ RawgClient rawgClient){
        //this.jogoRepository = jogoRepository,
        this.rawgClient = rawgClient;
    }
}
