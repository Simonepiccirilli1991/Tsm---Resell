package com.tsm.resell.db.pokemon.utils;


import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.tsm.resell.db.pokemon.exception.PokemonException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MapperReqToDto {


    ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());


    public Object mapRequestToDto(Object object, Class<?> c){

        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,false);
        mapper.configure(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES,false);
        try{

        }catch (Exception e){
            log.error("Error on mapRequestToDto for object: {} , with error: {}",object,e.getMessage());
            throw new PokemonException("Error on mapRequestToDto",e.getMessage());
        }
        return mapper.convertValue(object,c);
    }
}
