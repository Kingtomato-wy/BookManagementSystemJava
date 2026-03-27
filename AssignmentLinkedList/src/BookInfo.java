/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class BookInfo 
{
    private String bookID;
    private String bookTitle;
    private String bookAuthor;
    private String bookPublisher;
    private String bookCategory;
    private long bookISBN;
    private int bookQuantity;
    private double costPrice;
    private double sellPrice;
    
    public BookInfo(String bookID, String bookTitle, String bookAuthor, String bookPublisher, String bookCategory, long bookISBN, int bookQuantity, double costPrice, double sellPrice)
    {
        this.bookID = bookID;
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookPublisher = bookPublisher;
        this.bookCategory = bookCategory;
        this.bookISBN = bookISBN;
        this.bookQuantity = bookQuantity;
        this.costPrice = costPrice;
        this.sellPrice = sellPrice;
    }
    
    public String getBookID() 
    {
        return bookID;
    }

    public String getBookTitle() 
    {
        return bookTitle;
    }

    public String getBookAuthor() 
    {
        return bookAuthor;
    }

    public String getBookPublisher() 
    {
        return bookPublisher;
    }

    public String getBookCategory() 
    {
        return bookCategory;
    }

    public long getBookISBN() 
    {
        return bookISBN;
    }

    public int getBookQuantity() 
    {
        return bookQuantity;
    }

    public double getCostPrice() 
    {
        return costPrice;
    }

    public double getSellPrice() 
    {
        return sellPrice;
    }
}
