/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PC
 */
import java.util.ArrayList;
import java.util.List;

public class BookManager {
    // MUST be public static
    public static List<Books> bookList = new ArrayList<>();
    static {
        bookList.add(new Books("111", "Java Basics", "Author A", "Available"));
        bookList.add(new Books("222", "Swing UI", "Author B", "Available"));
    }
}