package com.example.demo.repo;

import com.example.demo.model.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class AccountRepo {
    public List<Account> getAccounts() {

        return List.of(
                new Account("Nguyen Van A", "a.nguyen@example.com", "password123"),
                new Account("Tran Thi B", "b.tran@example.com", "abc123456"),
                new Account("Le Van C", "c.le@example.com", "mypassword"),
                new Account("Pham Thi D", "d.pham@example.com", "pass12345"),
                new Account("Hoang Van E", "e.hoang@example.com", "qwertyui"),
                new Account("Nguyen Thi F", "f.nguyen@example.com", "admin2025"),
                new Account("Tran Van G", "g.tran@example.com", "hello2025"),
                new Account("Le Thi H", "h.le@example.com", "securepass"),
                new Account("Pham Van I", "i.pham@example.com", "java2025ok"),
                new Account("Hoang Thi J", "j.hoang@example.com", "mypassword1"));
    }
}
