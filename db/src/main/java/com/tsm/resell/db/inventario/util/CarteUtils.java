package com.tsm.resell.db.inventario.util;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.tsm.resell.db.carte.exception.CarteException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
@Slf4j
public class CarteUtils {


    private static ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule().addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(DateTimeFormatter.ISO_LOCAL_DATE_TIME)));


    public Object mapRequestToEntity(Object o, Class<?> c, String tracingId){

        mapper.configure(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES, false);
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,false);
        mapper.configure(DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES,false);
        try{
            return mapper.convertValue(o,c);
        }catch (Exception e){
            log.error("Error on mapRequestToEntity for object: {} , and tracingId: {}, with error: {}",o,tracingId,e.getMessage());
            throw new CarteException("Error on mapRequestToEntity",e.getMessage());
        }
    }
}
