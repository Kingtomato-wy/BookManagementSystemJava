
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

public class Search extends javax.swing.JFrame {
    
    private LinkedListOperation search;
    Node list;

    public Search() {
        search = new LinkedListOperation();
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        searchTitlePanel = new javax.swing.JPanel();
        searchTitle = new javax.swing.JLabel();
        searchBy = new javax.swing.JTabbedPane();
        bookTitleTab = new javax.swing.JPanel();
        bookTitleLabel = new javax.swing.JLabel();
        bookTitleEnter = new javax.swing.JTextField();
        searchTitleButton = new javax.swing.JButton();
        bookAuthorTab = new javax.swing.JPanel();
        searchAuthorButton = new javax.swing.JButton();
        bookAuthorLabel = new javax.swing.JLabel();
        bookAuthorEnter = new javax.swing.JTextField();
        bookPublisherTab = new javax.swing.JPanel();
        searchPublisherButton = new javax.swing.JButton();
        bookPublisherLabel = new javax.swing.JLabel();
        bookPublisherEnter = new javax.swing.JTextField();
        bookISBNTab = new javax.swing.JPanel();
        searchISBNButton = new javax.swing.JButton();
        bookISBNLabel = new javax.swing.JLabel();
        bookISBNEnter = new javax.swing.JTextField();
        bookIDTab = new javax.swing.JPanel();
        bookIDLabel = new javax.swing.JLabel();
        bookIDEnter = new javax.swing.JTextField();
        searchIDButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        viewTable = new javax.swing.JTable();
        deleteButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        searchTitle.setText("Search Book");

        javax.swing.GroupLayout searchTitlePanelLayout = new javax.swing.GroupLayout(searchTitlePanel);
        searchTitlePanel.setLayout(searchTitlePanelLayout);
        searchTitlePanelLayout.setHorizontalGroup(
            searchTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchTitlePanelLayout.createSequentialGroup()
                .addGap(441, 441, 441)
                .addComponent(searchTitle)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        searchTitlePanelLayout.setVerticalGroup(
            searchTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, searchTitlePanelLayout.createSequentialGroup()
                .addContainerGap(29, Short.MAX_VALUE)
                .addComponent(searchTitle)
                .addContainerGap())
        );

        bookTitleLabel.setText("Book Title: ");

        searchTitleButton.setText("Search");
        searchTitleButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchTitleButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout bookTitleTabLayout = new javax.swing.GroupLayout(bookTitleTab);
        bookTitleTab.setLayout(bookTitleTabLayout);
        bookTitleTabLayout.setHorizontalGroup(
            bookTitleTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookTitleTabLayout.createSequentialGroup()
                .addGroup(bookTitleTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bookTitleTabLayout.createSequentialGroup()
                        .addGap(240, 240, 240)
                        .addComponent(bookTitleLabel)
                        .addGap(18, 18, 18)
                        .addComponent(bookTitleEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(bookTitleTabLayout.createSequentialGroup()
                        .addGap(427, 427, 427)
                        .addComponent(searchTitleButton)))
                .addContainerGap(337, Short.MAX_VALUE))
        );
        bookTitleTabLayout.setVerticalGroup(
            bookTitleTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookTitleTabLayout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(bookTitleTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookTitleEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bookTitleLabel))
                .addGap(34, 34, 34)
                .addComponent(searchTitleButton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        searchBy.addTab("Book Title", bookTitleTab);

        searchAuthorButton.setText("Search");
        searchAuthorButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchAuthorButtonActionPerformed(evt);
            }
        });

        bookAuthorLabel.setText("Author: ");

        bookAuthorEnter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookAuthorEnterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout bookAuthorTabLayout = new javax.swing.GroupLayout(bookAuthorTab);
        bookAuthorTab.setLayout(bookAuthorTabLayout);
        bookAuthorTabLayout.setHorizontalGroup(
            bookAuthorTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookAuthorTabLayout.createSequentialGroup()
                .addGroup(bookAuthorTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bookAuthorTabLayout.createSequentialGroup()
                        .addGap(258, 258, 258)
                        .addComponent(bookAuthorLabel)
                        .addGap(18, 18, 18)
                        .addComponent(bookAuthorEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(bookAuthorTabLayout.createSequentialGroup()
                        .addGap(434, 434, 434)
                        .addComponent(searchAuthorButton)))
                .addContainerGap(334, Short.MAX_VALUE))
        );
        bookAuthorTabLayout.setVerticalGroup(
            bookAuthorTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookAuthorTabLayout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addGroup(bookAuthorTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookAuthorEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bookAuthorLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addComponent(searchAuthorButton)
                .addGap(29, 29, 29))
        );

        searchBy.addTab("Book Author", bookAuthorTab);

        searchPublisherButton.setText("Search");
        searchPublisherButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchPublisherButtonActionPerformed(evt);
            }
        });

        bookPublisherLabel.setText("Publisher: ");

        javax.swing.GroupLayout bookPublisherTabLayout = new javax.swing.GroupLayout(bookPublisherTab);
        bookPublisherTab.setLayout(bookPublisherTabLayout);
        bookPublisherTabLayout.setHorizontalGroup(
            bookPublisherTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookPublisherTabLayout.createSequentialGroup()
                .addContainerGap(304, Short.MAX_VALUE)
                .addGroup(bookPublisherTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bookPublisherTabLayout.createSequentialGroup()
                        .addComponent(bookPublisherLabel)
                        .addGap(18, 18, 18)
                        .addComponent(bookPublisherEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(277, 277, 277))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bookPublisherTabLayout.createSequentialGroup()
                        .addComponent(searchPublisherButton)
                        .addGap(435, 435, 435))))
        );
        bookPublisherTabLayout.setVerticalGroup(
            bookPublisherTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookPublisherTabLayout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(bookPublisherTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookPublisherEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bookPublisherLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(searchPublisherButton)
                .addGap(31, 31, 31))
        );

        searchBy.addTab("Publisher", bookPublisherTab);

        searchISBNButton.setText("Search");
        searchISBNButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchISBNButtonActionPerformed(evt);
            }
        });

        bookISBNLabel.setText("ISBN: ");

        javax.swing.GroupLayout bookISBNTabLayout = new javax.swing.GroupLayout(bookISBNTab);
        bookISBNTab.setLayout(bookISBNTabLayout);
        bookISBNTabLayout.setHorizontalGroup(
            bookISBNTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookISBNTabLayout.createSequentialGroup()
                .addGroup(bookISBNTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bookISBNTabLayout.createSequentialGroup()
                        .addGap(278, 278, 278)
                        .addComponent(bookISBNLabel)
                        .addGap(18, 18, 18)
                        .addComponent(bookISBNEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(bookISBNTabLayout.createSequentialGroup()
                        .addGap(446, 446, 446)
                        .addComponent(searchISBNButton)))
                .addContainerGap(326, Short.MAX_VALUE))
        );
        bookISBNTabLayout.setVerticalGroup(
            bookISBNTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookISBNTabLayout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addGroup(bookISBNTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookISBNEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bookISBNLabel))
                .addGap(33, 33, 33)
                .addComponent(searchISBNButton)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        searchBy.addTab("ISBN", bookISBNTab);

        bookIDLabel.setText("Book ID: ");

        searchIDButton.setText("Search");
        searchIDButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchIDButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout bookIDTabLayout = new javax.swing.GroupLayout(bookIDTab);
        bookIDTab.setLayout(bookIDTabLayout);
        bookIDTabLayout.setHorizontalGroup(
            bookIDTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookIDTabLayout.createSequentialGroup()
                .addGroup(bookIDTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bookIDTabLayout.createSequentialGroup()
                        .addGap(262, 262, 262)
                        .addComponent(bookIDLabel)
                        .addGap(18, 18, 18)
                        .addComponent(bookIDEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(bookIDTabLayout.createSequentialGroup()
                        .addGap(447, 447, 447)
                        .addComponent(searchIDButton)))
                .addContainerGap(324, Short.MAX_VALUE))
        );
        bookIDTabLayout.setVerticalGroup(
            bookIDTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookIDTabLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(bookIDTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookIDEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bookIDLabel))
                .addGap(37, 37, 37)
                .addComponent(searchIDButton)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        searchBy.addTab("Book ID", bookIDTab);

        viewTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Book ID", "TItle", "Author", "Publisher", "Category", "ISBN", "In-stock Quantity", "Cost", "Selling Price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(viewTable);

        deleteButton.setText("Delete Book");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });

        backButton.setText("Back");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(searchTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 943, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
            .addGroup(layout.createSequentialGroup()
                .addGap(203, 203, 203)
                .addComponent(backButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(deleteButton)
                .addGap(234, 234, 234))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchBy)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(searchTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(searchBy, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(deleteButton)
                    .addComponent(backButton))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void searchTitleButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchTitleButtonActionPerformed
        String title = bookTitleEnter.getText();
        table(title, "bookTitle");
    }//GEN-LAST:event_searchTitleButtonActionPerformed

    private void searchAuthorButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchAuthorButtonActionPerformed
        String author = bookAuthorEnter.getText();
        table(author, "bookAuthor");
    }//GEN-LAST:event_searchAuthorButtonActionPerformed

    private void searchPublisherButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchPublisherButtonActionPerformed
        String publisher = bookPublisherEnter.getText();
        table(publisher, "bookPublisher");
    }//GEN-LAST:event_searchPublisherButtonActionPerformed

    private void searchISBNButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchISBNButtonActionPerformed
        String ISBN = bookISBNEnter.getText();
        table(ISBN, "bookISBN");
    }//GEN-LAST:event_searchISBNButtonActionPerformed

    private void searchIDButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchIDButtonActionPerformed
        String id = bookIDEnter.getText();
        table(id, "bookID");
    }//GEN-LAST:event_searchIDButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        Inventory inventory = new Inventory();
        inventory.backInventory();
        dispose();
    }//GEN-LAST:event_backButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        BookAccess delete = new BookAccess();
        delete.show();
        dispose();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void bookAuthorEnterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookAuthorEnterActionPerformed
    }//GEN-LAST:event_bookAuthorEnterActionPerformed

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
            java.util.logging.Logger.getLogger(Search.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Search.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Search.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Search.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Search().setVisible(true);
            }
        });
    }
    
    public void table(String item, String target)
    {
        list = search.searchAll(item, target);
        DefaultTableModel book = (DefaultTableModel) viewTable.getModel();
        book.setRowCount(0);
        if (list != null) {
            Node current = list;
            do {
                Object[] data = {
                    current.books.getBookID(),
                    current.books.getBookTitle(),
                    current.books.getBookAuthor(),
                    current.books.getBookPublisher(),
                    current.books.getBookCategory(),
                    current.books.getBookISBN(),
                    current.books.getBookQuantity(),
                    current.books.getCostPrice(),
                    current.books.getSellPrice()
                };
                book.addRow(data);
                current = current.next;
            } while (current != list); // Stops when it loops back to head
        } else {
            JOptionPane.showMessageDialog(this, "No book found!");
        }
    }
 
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JTextField bookAuthorEnter;
    private javax.swing.JLabel bookAuthorLabel;
    private javax.swing.JPanel bookAuthorTab;
    private javax.swing.JTextField bookIDEnter;
    private javax.swing.JLabel bookIDLabel;
    private javax.swing.JPanel bookIDTab;
    private javax.swing.JTextField bookISBNEnter;
    private javax.swing.JLabel bookISBNLabel;
    private javax.swing.JPanel bookISBNTab;
    private javax.swing.JTextField bookPublisherEnter;
    private javax.swing.JLabel bookPublisherLabel;
    private javax.swing.JPanel bookPublisherTab;
    private javax.swing.JTextField bookTitleEnter;
    private javax.swing.JLabel bookTitleLabel;
    private javax.swing.JPanel bookTitleTab;
    private javax.swing.JButton deleteButton;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton searchAuthorButton;
    private javax.swing.JTabbedPane searchBy;
    private javax.swing.JButton searchIDButton;
    private javax.swing.JButton searchISBNButton;
    private javax.swing.JButton searchPublisherButton;
    private javax.swing.JLabel searchTitle;
    private javax.swing.JButton searchTitleButton;
    private javax.swing.JPanel searchTitlePanel;
    private javax.swing.JTable viewTable;
    // End of variables declaration//GEN-END:variables
}
