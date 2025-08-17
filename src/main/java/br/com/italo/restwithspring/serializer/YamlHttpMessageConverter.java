package br.com.italo.restwithspring.serializer;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.AbstractJackson2HttpMessageConverter;

// CLASSE PARA CONVERTER PARA YAML OS RETORNOS
public final class YamlHttpMessageConverter extends AbstractJackson2HttpMessageConverter {
    YamlHttpMessageConverter(ObjectMapper objectMapper) {
        super(new YAMLMapper()
                .setSerializationInclusion(JsonInclude.Include.NON_NULL), MediaType.parseMediaType("application/yaml"));
    }
}
