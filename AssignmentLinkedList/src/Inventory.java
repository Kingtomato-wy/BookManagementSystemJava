/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author User
 */
public class Inventory extends javax.swing.JFrame {
    private static boolean isSampleDataAdded = false;
    private LinkedListOperation add;

    public Inventory() {
        add = new LinkedListOperation();
        initComponents();
        
        // Check sample data is added
        if (!isSampleDataAdded) {
            addSampleBook();
            isSampleDataAdded = true;
        }
    }
    
    // Add sample data
    public void addSampleBook(){
        BookInfo book1 = new BookInfo("B001", "The Great Gatsby", "F. Scott Fitzgerald", "Scribner", "Fiction", 9780743273565L, 10, 20.00, 25.00);
        BookInfo book2 = new BookInfo("B002", "1984", "George Orwell", "Secker & Warburg", "Dystopian", 9780451524935L, 15, 18.00, 22.50);
        BookInfo book3 = new BookInfo("B003", "To Kill a Mockingbird", "Harper Lee", "J.B. Lippincott & Co.", "Classic", 9780061120084L, 8, 21.00, 28.00);

        add.AddBookSingly(book1);
        add.AddBookSingly(book2);
        add.AddBookSingly(book3);
        
        add.AddBookDoubly(book1);
        add.AddBookDoubly(book2);
        add.AddBookDoubly(book3);
        
        add.AddBookCircularSingly(book1);
        add.AddBookCircularSingly(book2);
        add.AddBookCircularSingly(book3);
        
        add.AddBookCircularDoubly(book1);
        add.AddBookCircularDoubly(book2);
        add.AddBookCircularDoubly(book3);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bookListing = new javax.swing.JButton();
        addBookButton = new javax.swing.JButton();
        bookDetailsButton = new javax.swing.JButton();
        searchButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        bookListing.setText("Book Listing");
        bookListing.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bookListingMouseClicked(evt);
            }
        });
        bookListing.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookListingActionPerformed(evt);
            }
        });

        addBookButton.setText("Add Book");
        addBookButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBookButtonActionPerformed(evt);
            }
        });

        bookDetailsButton.setText("Book Details");
        bookDetailsButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookDetailsButtonActionPerformed(evt);
            }
        });

        searchButton.setText("Search");
        searchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(215, 215, 215)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(bookListing, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(bookDetailsButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(searchButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(addBookButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(221, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(77, 77, 77)
                .addComponent(addBookButton, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(bookListing)
                .addGap(18, 18, 18)
                .addComponent(bookDetailsButton)
                .addGap(18, 18, 18)
                .addComponent(searchButton)
                .addContainerGap(77, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bookListingMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bookListingMouseClicked
        BookListing view = new BookListing();
        view.outputBookListing();
        view.show();
        dispose();
    }//GEN-LAST:event_bookListingMouseClicked

    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
        Search search = new Search();
        search.show();
        dispose();
    }//GEN-LAST:event_searchButtonActionPerformed

    private void addBookButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBookButtonActionPerformed
        AddBook ab = new AddBook();
        ab.generateBookID();
        ab.show();
        dispose();
    }//GEN-LAST:event_addBookButtonActionPerformed

    private void bookDetailsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookDetailsButtonActionPerformed
        BookAccess show = new BookAccess();
        show.show();
        dispose();
    }//GEN-LAST:event_bookDetailsButtonActionPerformed

    private void bookListingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookListingActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bookListingActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Inventory().setVisible(true);
            }
        });
    }
    
    public void backInventory() 
    {
        show();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBookButton;
    private javax.swing.JButton bookDetailsButton;
    private javax.swing.JButton bookListing;
    private javax.swing.JButton searchButton;
    // End of variables declaration//GEN-END:variables
}
