//package com.Zerodha.Config;
//
//import com.Zerodha.Entity.Holding;
//import com.Zerodha.Entity.Order;
//import com.Zerodha.Entity.Position;
//import org.bson.Document;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.data.mongodb.core.MongoTemplate;
//import org.springframework.data.mongodb.core.query.Criteria;
//import org.springframework.data.mongodb.core.query.Query;
//import org.springframework.data.mongodb.core.query.Update;
//import tools.jackson.databind.ObjectMapper;
//
//import java.io.IOException;
//import java.io.InputStream;
//import java.util.List;
//
//@Configuration
//public class DataInitializerConfig{
//    @Bean
//    CommandLineRunner initDatabase(MongoTemplate mongoTemplate, ObjectMapper objectMapper) throws IOException {
//        return args-> {
//            String[] jsonFiles={"order.json","holding.json","position.json"};
//            for (String fileName:jsonFiles){
//                try{
//                    ClassPathResource resource=new ClassPathResource(fileName);
//                    if (!resource.exists()){
//                        System.out.println("File not found, skipping:"+ fileName);
//                        continue;
//                    }
//                    try(InputStream is=resource.getInputStream()){
//                        Class<?> targetClass;
//                        if (fileName.equals("order.json")){
//                            targetClass= Order.class;
//                        } else if (fileName.equals("holding.json")) {
//                            targetClass= Holding.class;
//                        } else if (fileName.equals("position.json")) {
//                            targetClass= Position.class;
//                        }else {
//                            System.out.println("unknown file configuration:"+fileName);
//                            continue;
//                        }
//                        List<?> documents=objectMapper.readValue(
//                                is,objectMapper.getTypeFactory().constructCollectionType(List.class,targetClass)
//                        );
//                        if (documents!=null && !documents.isEmpty()){
//                            int insertOrUpdateCount=0;
//                            for (Object doc:documents){
//                                Document bsonDoc=new Document();
//                                mongoTemplate.getConverter().write(doc,bsonDoc);
//                                Object uniqueId=bsonDoc.get("_id");
//                                if (uniqueId!=null){
//                                    Query query=new Query(Criteria.where("_id").is(uniqueId));
//                                    Update update=Update.fromDocument(bsonDoc);
//                                    mongoTemplate.upsert(query,update,targetClass);
//                                    insertOrUpdateCount++;
//                                }else {
//                                    mongoTemplate.save(doc);
//                                }
//                            }
//                        }
//                        System.out.println("Successfully processed file:" + fileName);
//                    }
//                } catch (Exception e) {
//                    System.err.println("Error processing file"+fileName+":"+e.getMessage());
//                }
//            }
//        };
//    }
//}
