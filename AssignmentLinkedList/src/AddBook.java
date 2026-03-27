
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author User
 */
public class AddBook extends javax.swing.JFrame {

    private LinkedListOperation add;
    
    public AddBook() {
        add = new LinkedListOperation();
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bookIDEnter = new javax.swing.JTextField();
        bookIDLabel = new javax.swing.JLabel();
        bookTitleLabel = new javax.swing.JLabel();
        bookAuthorLabel = new javax.swing.JLabel();
        bookPublisherLabel = new javax.swing.JLabel();
        bookCategoryLabel = new javax.swing.JLabel();
        bookQuanLabel = new javax.swing.JLabel();
        costPriceLabel = new javax.swing.JLabel();
        sellPriceLabel = new javax.swing.JLabel();
        addBookButton = new javax.swing.JButton();
        bookTitleEnter = new javax.swing.JTextField();
        bookPublisherEnter = new javax.swing.JTextField();
        bookAuthorEnter = new javax.swing.JTextField();
        bookQuanEnter = new javax.swing.JTextField();
        sellPriceEnter = new javax.swing.JTextField();
        costPriceEnter = new javax.swing.JTextField();
        titlePanel = new javax.swing.JPanel();
        addBookTitle = new javax.swing.JLabel();
        bookISBNEnter = new javax.swing.JTextField();
        bookISBNLabel = new javax.swing.JLabel();
        backButton = new javax.swing.JButton();
        bookCategoryEnter = new javax.swing.JComboBox<>();
        errorISBN = new javax.swing.JLabel();
        errorSell = new javax.swing.JLabel();
        errorCost = new javax.swing.JLabel();
        errorQuan = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        bookIDEnter.setEditable(false);
        bookIDEnter.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        bookIDLabel.setText("Book ID: ");

        bookTitleLabel.setText("Book Title: ");

        bookAuthorLabel.setText("Book Author: ");

        bookPublisherLabel.setText("Book Publisher ");

        bookCategoryLabel.setText("Book Category: ");

        bookQuanLabel.setText("Book Quantity: ");

        costPriceLabel.setText("Cost Price: ");

        sellPriceLabel.setText("Selling Price: ");

        addBookButton.setText("Add Book");
        addBookButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBookButtonActionPerformed(evt);
            }
        });

        bookQuanEnter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bookQuanEnterMouseClicked(evt);
            }
        });

        sellPriceEnter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sellPriceEnterMouseClicked(evt);
            }
        });

        costPriceEnter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                costPriceEnterMouseClicked(evt);
            }
        });

        addBookTitle.setText("Add Book");

        javax.swing.GroupLayout titlePanelLayout = new javax.swing.GroupLayout(titlePanel);
        titlePanel.setLayout(titlePanelLayout);
        titlePanelLayout.setHorizontalGroup(
            titlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, titlePanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(addBookTitle)
                .addGap(323, 323, 323))
        );
        titlePanelLayout.setVerticalGroup(
            titlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(titlePanelLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(addBookTitle)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        bookISBNEnter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bookISBNEnterMouseClicked(evt);
            }
        });

        bookISBNLabel.setText("Book ISBN: ");

        backButton.setText("Back");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });

        bookCategoryEnter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Fiction", "Non-fiction" }));

        errorISBN.setForeground(new java.awt.Color(255, 51, 0));

        errorSell.setForeground(new java.awt.Color(255, 0, 0));

        errorCost.setForeground(new java.awt.Color(255, 0, 0));

        errorQuan.setForeground(new java.awt.Color(255, 51, 0));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(titlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(159, 159, 159)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(bookTitleLabel)
                            .addComponent(bookAuthorLabel)
                            .addComponent(bookPublisherLabel, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(bookQuanLabel, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addGap(87, 87, 87)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(bookTitleEnter)
                            .addComponent(bookAuthorEnter)
                            .addComponent(bookPublisherEnter)
                            .addComponent(bookIDEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(bookIDLabel)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(bookCategoryLabel)
                        .addGap(84, 84, 84)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(bookQuanEnter)
                            .addComponent(bookCategoryEnter, 0, 239, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(bookISBNLabel)
                                .addGap(107, 107, 107))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(sellPriceLabel)
                                    .addComponent(costPriceLabel))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(errorSell, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(errorCost, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(bookISBNEnter, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(costPriceEnter, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(sellPriceEnter, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(errorISBN, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(0, 0, Short.MAX_VALUE))
                                .addComponent(errorQuan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addGap(125, 125, 125))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(backButton)
                .addGap(122, 122, 122)
                .addComponent(addBookButton)
                .addGap(207, 207, 207))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(titlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookIDLabel)
                    .addComponent(bookIDEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(bookTitleLabel)
                    .addComponent(bookTitleEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(bookAuthorLabel)
                    .addComponent(bookAuthorEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookPublisherEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bookPublisherLabel))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookCategoryEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bookCategoryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookQuanEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bookQuanLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(errorQuan, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookISBNEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bookISBNLabel))
                .addGap(5, 5, 5)
                .addComponent(errorISBN, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(costPriceLabel)
                    .addComponent(costPriceEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(errorCost, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(sellPriceEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sellPriceLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(errorSell, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addBookButton)
                    .addComponent(backButton))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addBookButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBookButtonActionPerformed
        // Declaration
        String bookID, bookTitle, bookAuthor, bookPublisher, bookCategory, stringISBN;
        long bookISBN;
        int bookQuantity = 0;
        double costPrice = 0, sellPrice = 0;
        
        // Get items in input field
        bookID = bookIDEnter.getText();
        bookTitle = bookTitleEnter.getText();
        bookAuthor = bookAuthorEnter.getText();
        bookPublisher = bookPublisherEnter.getText();
        bookCategory = (String)bookCategoryEnter.getSelectedItem();
        stringISBN = bookISBNEnter.getText();
        bookQuantity = Integer.parseInt(bookQuanEnter.getText());
        costPrice = Double.parseDouble(costPriceEnter.getText());
        sellPrice = Double.parseDouble(sellPriceEnter.getText());
        
        // Innput Validation
        if (bookQuantity<0||costPrice<0||sellPrice<0||stringISBN.length()!=13||costPrice>=sellPrice)
        {
            if (bookQuantity<0)
                errorQuan.setText("Invalid input! Must not less than 0! ");
            if (costPrice<0)
                errorCost.setText("Invalid input! Must not less than 0! ");
            if (sellPrice<0)
                errorSell.setText("Invalid input! Must not less than 0! ");
            if (stringISBN.length()!=13)
                errorISBN.setText("Invalid input! Must contain 13 numbers! ");
            if (costPrice>=sellPrice)
                errorSell.setText("Sell price cannot be smaller than cost price! ");
        }
        else
        {
            // Convert input to valid data type / format
            bookISBN = Long.parseLong(stringISBN); 
            BookInfo books = new BookInfo (bookID, bookTitle, bookAuthor, bookPublisher, bookCategory, bookISBN, bookQuantity, costPrice, sellPrice);
            
            // Add Books to 4 Linked List
            add.AddBookSingly(books);
            add.AddBookDoubly(books);
            add.AddBookCircularSingly(books);
            add.AddBookCircularDoubly(books);
            
            // Show success message
            JOptionPane.showMessageDialog(this, "Book added successfully! ");
            back();
        }
    }//GEN-LAST:event_addBookButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        back();
    }//GEN-LAST:event_backButtonActionPerformed

    private void bookQuanEnterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bookQuanEnterMouseClicked
        errorISBN.setText(" ");
    }//GEN-LAST:event_bookQuanEnterMouseClicked

    private void costPriceEnterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_costPriceEnterMouseClicked
        errorCost.setText(" ");
    }//GEN-LAST:event_costPriceEnterMouseClicked

    private void sellPriceEnterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sellPriceEnterMouseClicked
        errorSell.setText(" ");
    }//GEN-LAST:event_sellPriceEnterMouseClicked

    private void bookISBNEnterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bookISBNEnterMouseClicked
        errorISBN.setText(" ");
    }//GEN-LAST:event_bookISBNEnterMouseClicked

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AddBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddBook().setVisible(true);
            }
        });
    }
    
    public void generateBookID()
    {
        int newNumID = 1; 
        String newID;

        add.sortBooks("bookid");
        String[] bookIDList = add.getBookID();

        switch (bookIDList.length) {
            case 0:
                newNumID = 1;
                break;
            case 1:
                String numPart = bookIDList[0].substring(1);
                int num = Integer.parseInt(numPart);
                if (num != 1)
                    newNumID = 1;
                else
                    newNumID = 2;
                break;
            default:
                boolean foundGap = false;
                for (int i = 0; i < bookIDList.length - 1; i++) {
                    num = Integer.parseInt(bookIDList[i].substring(1));
                    int nextNum = Integer.parseInt(bookIDList[i + 1].substring(1));
                    
                    if ((num + 1) != nextNum) {
                        newNumID = num + 1;
                        foundGap = true;
                        break;
                    }
                }   if (!foundGap) {
                    newNumID = Integer.parseInt(bookIDList[bookIDList.length - 1].substring(1)) + 1;
                }   break;
        }
        newID = String.format("B%03d", newNumID); 
        bookIDEnter.setText(newID);
    }

    
    public void back()
    {
        Inventory inventory = new Inventory();
        inventory.backInventory();
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBookButton;
    private javax.swing.JLabel addBookTitle;
    private javax.swing.JButton backButton;
    private javax.swing.JTextField bookAuthorEnter;
    private javax.swing.JLabel bookAuthorLabel;
    private javax.swing.JComboBox<String> bookCategoryEnter;
    private javax.swing.JLabel bookCategoryLabel;
    private static javax.swing.JTextField bookIDEnter;
    private javax.swing.JLabel bookIDLabel;
    private javax.swing.JTextField bookISBNEnter;
    private javax.swing.JLabel bookISBNLabel;
    private javax.swing.JTextField bookPublisherEnter;
    private javax.swing.JLabel bookPublisherLabel;
    private javax.swing.JTextField bookQuanEnter;
    private javax.swing.JLabel bookQuanLabel;
    private javax.swing.JTextField bookTitleEnter;
    private javax.swing.JLabel bookTitleLabel;
    private javax.swing.JTextField costPriceEnter;
    private javax.swing.JLabel costPriceLabel;
    private javax.swing.JLabel errorCost;
    private javax.swing.JLabel errorISBN;
    private javax.swing.JLabel errorQuan;
    private javax.swing.JLabel errorSell;
    private javax.swing.JTextField sellPriceEnter;
    private javax.swing.JLabel sellPriceLabel;
    private javax.swing.JPanel titlePanel;
    // End of variables declaration//GEN-END:variables
}
