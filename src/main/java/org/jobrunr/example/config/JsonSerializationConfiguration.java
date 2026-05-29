package org.jobrunr.example.config;

import org.jobrunr.utils.mapper.jackson3.Jackson3JsonMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.core.StreamReadConstraints;
import tools.jackson.core.json.JsonFactory;
import tools.jackson.databind.json.JsonMapper;

@Configuration
public class JsonSerializationConfiguration {

    @Bean("jobrunrJsonMapper")
    public Jackson3JsonMapper jacksonJsonMapper() {
        var jsonFactory = JsonFactory.builder()
                .streamReadConstraints(StreamReadConstraints.builder().maxStringLength(40000000).build())
                .build();
        var jsonMapper = new Jackson3JsonMapper(JsonMapper.builder(jsonFactory));
        return jsonMapper;
    }
}
