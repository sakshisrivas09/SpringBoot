package com.example.repository;
import com.example.db.DatebaseConnection;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {
    private DatebaseConnection db;

    public UserRepository(DatebaseConnection db) {
        this.db = db;
    }
   public List<String> findAll(){
        return db.getUsers();

   }
   public void save(String user){
        db.addUser(user);
   }
}
