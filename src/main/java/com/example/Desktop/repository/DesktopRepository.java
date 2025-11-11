package com.example.Desktop.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;
import com.example.Desktop.models.Desktop;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import java.util.List;

@Repository
public class DesktopRepository {

    @Autowired
    private MongoTemplate mongo;

    // fetch all computers available
    public List<Desktop> getAllDesktops() {
        Query query = new Query();
        return mongo.find(query, Desktop.class);
    }

    // add a new computer
    public Desktop addDesktop(Desktop desktop) {
        return mongo.save(desktop);
    }

    // delete a computer by id
    public void deleteDesktop(String id) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(id));
        mongo.remove(query, Desktop.class);
    }

    // find a computer by id
    public Desktop findById(String id) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(id));
        return mongo.findOne(query, Desktop.class);
    }

    // find a computer by cpu
    public List<Desktop> findByCPU(String cpu) {
        Query query = new Query();
        query.addCriteria(Criteria.where("CPU").is(cpu));
        return mongo.find(query, Desktop.class);
    }

    // find a computer by price less than or equal to given price
    public List<Desktop> findByPriceLessThanEqual(Double price) {
        Query query = new Query();
        query.addCriteria(Criteria.where("price").lte(price));
        return mongo.find(query, Desktop.class);
    }

    // find a computer by RAM
    public List<Desktop> findByRAM(String ram) {
        Query query = new Query();
        query.addCriteria(Criteria.where("RAM").is(ram));
        return mongo.find(query, Desktop.class);
    }

    // find a computer by gpu
    public List<Desktop> findByGPU(String gpu) {
        Query query = new Query();
        query.addCriteria(Criteria.where("GPU").is(gpu));
        return mongo.find(query, Desktop.class);
    }
}