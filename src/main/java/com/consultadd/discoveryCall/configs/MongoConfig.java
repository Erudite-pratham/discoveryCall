package com.consultadd.discoveryCall.configs;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@Configuration
@EnableMongoAuditing
public class MongoConfig {

//    @Bean
//    public MappingMongoConverter mappingMongoConverter(
//            MongoDatabaseFactory factory,
//            MongoMappingContext context,
//            MongoCustomConversions conversions) throws Exception {
//
//        MappingMongoConverter converter =
//                new MappingMongoConverter(factory, context);
//        converter.setCustomConversions(conversions);
//
//        // 🔥 Disable _class field
//        converter.setTypeMapper(new DefaultMongoTypeMapper(null));
//
//        converter.afterPropertiesSet();
//        return converter;
//    }
}

