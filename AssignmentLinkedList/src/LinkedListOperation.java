//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class LinkedListOperation{
    private static Node headSingly = null; // Singly Linked List
    private static Node headDoubly = null; // Doubly Linked List
    private static Node headCircularSIngly = null; // Circular Singly Linked List
    public static Node headCircularDoubly = null; // Circular Doubly Linked List


    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////ADD BOOK METHOD////////////////////////////////////////////////
    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
    // Add book into SIngly Linked List
    public void AddBookSingly(BookInfo books) {
        Node newBook = new Node(books);

        if (headSingly == null) {
            headSingly = newBook;
        } else {
            Node temp = headSingly;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newBook;
        }
    }
    
    // Add book into Doubly Linked List
    public void AddBookDoubly(BookInfo books) {
        Node newBook = new Node(books);

        // If the list is empty, make this new book the head
        if (headDoubly == null) {
            headDoubly = newBook; // Set the first book as head
        } else {
            Node temp = headDoubly;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newBook;
            newBook.prev = temp;
        }
    }
    
    // Add book into Circular Singly Linked List
    public void AddBookCircularSingly(BookInfo book) {
        Node newBook = new Node(book);
        
        if (headCircularSIngly == null) {
            headCircularSIngly = newBook;
            headCircularSIngly.next = headCircularSIngly;  // Circular to self
        } else {
            Node temp = headCircularSIngly;
            while (temp.next != headCircularSIngly) {
                temp = temp.next;
            }
            temp.next = newBook;
            newBook.next = headCircularSIngly;
            // Do NOT update head
        }
    }
    
    // Add book into Circular Doubly Linked List
    public void AddBookCircularDoubly(BookInfo data) {
        Node newBook = new Node(data);

        if (headCircularDoubly == null) {
            headCircularDoubly = newBook;
            newBook.next = headCircularDoubly;
            newBook.prev = headCircularDoubly;
        } else {
            Node tail = headCircularDoubly.prev;
            tail.next = newBook;
            newBook.prev = tail;
            newBook.next = headCircularDoubly;
            headCircularDoubly.prev = newBook;
        }
    }
    
    
    
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////REMOVE BOOK METHOD////////////////////////////////////////////////
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
    // Remove book from Singly Linked List
    public void deleteBookSingly(String bookID)
    {
        Node curr = headSingly;
        Node prev = null;

        // If the head needs to be removed
        if (curr != null && curr.books.getBookID().equals(bookID)) {
            headSingly = curr.next;
            return;
        }

        // Search for the bookID to delete
        while (curr != null && !curr.books.getBookID().equals(bookID)) {
            prev = curr;
            curr = curr.next;
        }

        // If the book was found
        if (curr != null) {
            prev.next = curr.next;
        }
    }
    
    // Remove book from Doubly Linked List
    public void deleteBookDoubly(String bookID)
    {        
        Node temp = headDoubly;
        while (temp != null) {
            if (temp.books.getBookID().equals(bookID)) {
                if (temp.prev != null) {
                    temp.prev.next = temp.next;
                } else {
                    headDoubly = temp.next; // deleting the head
                }
                
                if (temp.next != null) {
                    temp.next.prev = temp.prev;
                }
            }
            temp = temp.next;
        }
    }
    
    // Remove book from Circular Singly Linked List
    public void deleteBookCircularSingly(String bookID) {
        if (headCircularSIngly == null) {
            return;
        }

        Node current = headCircularSIngly;
        Node prev = null;

        // Case 1: Only one node
        if (headCircularSIngly.next == headCircularSIngly && headCircularSIngly.books.getBookID().equals(bookID)) {
            headCircularSIngly = null;
            return;
        }

        // Case 2: Head node matches
        if (headCircularSIngly.books.getBookID().equals(bookID)) {
            Node last = headCircularSIngly;
            while (last.next != headCircularSIngly) {
                last = last.next;
            }
            headCircularSIngly = headCircularSIngly.next;
            last.next = headCircularSIngly;
            return;
        }

        // Case 3: Middle or last node
        do {
            prev = current;
            current = current.next;
            if (current.books.getBookID().equals(bookID)) {
                prev.next = current.next;
                return;
            }
        } while (current != headCircularSIngly);
    }
    
    // Remove book from Circular Doubly Linked List
    public void deleteBookCircularDoubly(String bookID) {
        if (headCircularDoubly == null) {
            return;
        }

        Node temp = headCircularDoubly;
        Node toDelete = null;

        //tartget the delete book
        do {
            if (temp.books.getBookID().equals(bookID)) {
                toDelete = temp;
                break;
            }
            temp = temp.next;
        } while (temp != headCircularDoubly);

        if (toDelete == null) {
            return;
        }

        // Only one node in the list
        if (toDelete.next == toDelete && toDelete.prev == toDelete) {
            headCircularDoubly = null;
        } else {
            // More than one node
            toDelete.prev.next = toDelete.next;
            toDelete.next.prev = toDelete.prev;

            // If deleting head, move head to next
            if (toDelete == headCircularDoubly) {
                headCircularDoubly = toDelete.next;
            }
        }
    }
    
    
    
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////SORT BOOK METHOD////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
    // Sort Book (Singly Linked List)
    public void sortBooks(String sortBy) {
        if (headSingly == null || headSingly.next == null) return;

        boolean swapped;
        do {
            swapped = false;
            Node current = headSingly;
            while (current.next != null) {
                boolean shouldSwap = false;

                switch (sortBy.toLowerCase()) {
                    case "bookid":
                        if (current.books.getBookID().compareTo(current.next.books.getBookID()) > 0)
                            shouldSwap = true;
                        break;
                    case "title":
                        if (current.books.getBookTitle().compareTo(current.next.books.getBookTitle()) > 0)
                            shouldSwap = true;
                        break;
                    case "quantity":
                        if (current.books.getBookQuantity() > current.next.books.getBookQuantity())
                            shouldSwap = true;
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Invalid sort key: " + sortBy);
                        return;
                }

                if (shouldSwap) {
                    BookInfo temp = current.books;
                    current.books = current.next.books;
                    current.next.books = temp;
                    swapped = true;
                }

                current = current.next;
            }
        } while (swapped);
    }
    
    
    
    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////BOOK LISTING METHOD////////////////////////////////////////////////
    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////
         
    // View Sorted Book (Singly Linked List)
    public BookInfo[] viewSortedBook()
    {
        if (headSingly == null) {
            return new BookInfo[0];  // return an empty array if no books
        }
        
        // Traverse Linked-List to count book records
        Node temp = headSingly;
        int count = 0;
        
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        // Create array with exact size
        BookInfo[] books = new BookInfo[count];

        // Traverse Linked-List to fill the array
        temp = headSingly;
        int index = 0;
        while (temp != null) {
            books[index++] = temp.books; 
            temp = temp.next;
        }

        return books;
    }
    
    // View Book Listing (Doubly Linked List)
    public BookInfo[] viewAllBook()
    {
        if (headDoubly == null) {
            JOptionPane.showMessageDialog(null, "No book found! ");
            return new BookInfo[0];  // return an empty array if no books
        }
        
        // Traverse Linked-List to count book records
        Node temp = headDoubly;
        int count = 0;
        
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        // Create array with exact size
        BookInfo[] books = new BookInfo[count];

        // Traverse Linked-List to fill the array
        temp = headDoubly;
        int index = 0;
        while (temp != null) {
            books[index++] = temp.books; 
            temp = temp.next;
        }

        return books;
    }
    
    // View Current Accessed Book (Circular Singly Linked List)
    public BookInfo[] viewCurrentAccessedBook()
    {
        if (headCircularSIngly == null) {
            JOptionPane.showMessageDialog(null, "No book found! ");
            return new BookInfo[0];  // return an empty array if no books
        }

        // Step 1: Count how many books (nodes)
        Node temp = headCircularSIngly;
        int count = 0;
        do {
            count++;
            temp = temp.next;
        } while (temp != headCircularSIngly);

        // Step 2: Fill array with books
        BookInfo[] books = new BookInfo[count];
        temp = headCircularSIngly;
        int index = 0;
        do {
            books[index++] = temp.books;
            temp = temp.next;
        } while (temp != headCircularSIngly);

        return books;
    }
    
    
    
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////SEARCH BOOK METHOD////////////////////////////////////////////////
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
    // Search Book (Circular Singly Linked List)
    public void searchBookDetails(String item, BookAccess updateFrame) {
        if (headCircularSIngly == null) {
            JOptionPane.showMessageDialog(null, "No books in the list.");
            return;
        }

        Node current = headCircularSIngly;
        boolean found = false;

        do {
            if (current.books.getBookID().equals(item)) {
                found = true;

                updateFrame.getResult(
                    current.books.getBookID(),
                    current.books.getBookTitle(),
                    current.books.getBookAuthor(),
                    current.books.getBookPublisher(),
                    current.books.getBookCategory(),
                    current.books.getBookISBN(),
                    current.books.getBookQuantity(),
                    current.books.getCostPrice(),
                    current.books.getSellPrice()
                );
                recentlyAccessed(current);
                break;
            }
            current = current.next;
        } while (current != headCircularSIngly);  // loop until you come back to the start

        if (!found) {
            JOptionPane.showMessageDialog(null, "Book ID not found!");
        }
    }
    
    // Search Book (Circular Doubly Linked List)
    public Node searchAll(String item, String target) {
        if (headCircularDoubly == null) {
            JOptionPane.showMessageDialog(null, "No book found! ");
            return null;
        }

        Node resultHead = null;
        Node resultTail = null;
        Node current = headCircularDoubly;

        do {
            boolean match = false;

            switch (target) {
                case "bookID":
                    match = current.books.getBookID().equalsIgnoreCase(item);
                    break;
                case "bookTitle":
                    match = current.books.getBookTitle().equalsIgnoreCase(item);
                    break;
                case "bookAuthor":
                    match = current.books.getBookAuthor().equalsIgnoreCase(item);
                    break;
                case "bookPublisher":
                    match = current.books.getBookPublisher().equalsIgnoreCase(item);
                    break;
                case "bookISBN":
                    try {
                        long isbnTarget = Long.parseLong(item);
                        match = current.books.getBookISBN() == isbnTarget;
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Invalid ISBN format! ");
                    }
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid search target! ");
            }

            if (match) {
                Node newNode = new Node(current.books);

                if (resultHead == null) {
                    resultHead = newNode;
                    resultTail = newNode;
                    newNode.next = newNode;
                    newNode.prev = newNode;
                } else {
                    // Insert newNode at the end
                    newNode.prev = resultTail;
                    newNode.next = resultHead;
                    resultTail.next = newNode;
                    resultHead.prev = newNode;
                    resultTail = newNode;
                }
            }

            current = current.next;
        } while (current != headCircularDoubly);

        if (resultHead == null) {
            JOptionPane.showMessageDialog(null, "No books found! ");
        }

        return resultHead;
    }
    
    
    
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////RECENT ACCESSED METHOD////////////////////////////////////////////////
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
    // Recently Accessed Book (Circular-Singly Linked List)
    private void recentlyAccessed(Node node) {
        if (node == headCircularSIngly || headCircularSIngly == null || headCircularSIngly.next == headCircularSIngly) return;

        Node prev = null;
        Node current = headCircularSIngly;

        // Find the node and its previous
        do {
            if (current == node) break;
            prev = current;
            current = current.next;
        } while (current != headCircularSIngly);

        if (current != node) return; // Node not found somehow

        // Detach node
        prev.next = node.next;

        // Find the last node to fix circular link
        Node last = headCircularSIngly;
        while (last.next != headCircularSIngly) {
            last = last.next;
        }

        // Move node to head
        node.next = headCircularSIngly;
        headCircularSIngly = node;
        last.next = headCircularSIngly;
    }
    

    
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////OTHERSSSSSSSS////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Get all Book ID from linked list
    public String[] getBookID()
    {
        ArrayList<String> bookIDList = new ArrayList<>();

        Node current = headDoubly;
        while (current != null) {
            bookIDList.add(current.books.getBookID());
            current = current.next;
        }

        return bookIDList.toArray(new String[0]);
    }
    
    //View Book Function
    public int GetRow()
    {
        int row = 0;
        return row; 
    }
   
}