/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author User
 */
public class Node {
    BookInfo books;
    Node prev;
    Node next;
    
    
    public Node(BookInfo books) {
        this.books = books;
        this.prev = null;
        this.next = null;
    }
}
