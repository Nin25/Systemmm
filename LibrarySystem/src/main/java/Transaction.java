/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PC
 */
import java.util.*;
public class Transaction {
   
    String username;
    String bookTitle;
    String status;
    String action; // Borrowed / Returned / Purchased

    public Transaction(String username, String bookTitle, String action, String status) {
        this.username = username;
        this.bookTitle = bookTitle;
        this.action = action;
        this.status = status;
    }
    public String getUsername() { return username; }
    public String getBookTitle() { return bookTitle; }
    public String getAction() { return action; }
    public String getStatus() { return status; }

class TransactionManager {
    static List<Transaction> transactions = new ArrayList<>();
}
}
