
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

public class BookListing extends javax.swing.JFrame {
    private LinkedListOperation get;
    
    public BookListing() {
        get = new LinkedListOperation();
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        sortSelect = new javax.swing.JComboBox<>();
        sortButton = new javax.swing.JButton();
        viewSearch = new javax.swing.JButton();
        viewUpdate = new javax.swing.JButton();
        viewBack = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        viewTable = new javax.swing.JTable();
        viewSearch1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("View Book");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(538, 538, 538)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(33, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(29, 29, 29))
        );

        sortSelect.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Book ID", "Title", "Quantity"}));
        sortSelect.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sortSelectActionPerformed(evt);
            }
        });

        sortButton.setText("Sort");
        sortButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sortButtonActionPerformed(evt);
            }
        });

        viewSearch.setText("Search");
        viewSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewSearchActionPerformed(evt);
            }
        });

        viewUpdate.setText("Delete Record");
        viewUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewUpdateActionPerformed(evt);
            }
        });

        viewBack.setText("Back");
        viewBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewBackActionPerformed(evt);
            }
        });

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
        if (viewTable.getColumnModel().getColumnCount() > 0) {
            viewTable.getColumnModel().getColumn(0).setResizable(false);
            viewTable.getColumnModel().getColumn(0).setPreferredWidth(5);
            viewTable.getColumnModel().getColumn(1).setResizable(false);
            viewTable.getColumnModel().getColumn(1).setPreferredWidth(70);
            viewTable.getColumnModel().getColumn(2).setResizable(false);
            viewTable.getColumnModel().getColumn(2).setPreferredWidth(50);
            viewTable.getColumnModel().getColumn(3).setResizable(false);
            viewTable.getColumnModel().getColumn(3).setPreferredWidth(50);
            viewTable.getColumnModel().getColumn(4).setResizable(false);
            viewTable.getColumnModel().getColumn(4).setPreferredWidth(20);
            viewTable.getColumnModel().getColumn(5).setResizable(false);
            viewTable.getColumnModel().getColumn(5).setPreferredWidth(15);
            viewTable.getColumnModel().getColumn(6).setResizable(false);
            viewTable.getColumnModel().getColumn(6).setPreferredWidth(20);
            viewTable.getColumnModel().getColumn(7).setResizable(false);
            viewTable.getColumnModel().getColumn(7).setPreferredWidth(8);
            viewTable.getColumnModel().getColumn(8).setResizable(false);
            viewTable.getColumnModel().getColumn(8).setPreferredWidth(15);
        }

        viewSearch1.setText("Recently Accessed");
        viewSearch1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewSearch1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1015, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(sortSelect, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(sortButton, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(viewBack, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(viewSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(viewSearch1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(viewUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(28, 28, 28)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(sortSelect, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sortButton, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(viewSearch1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(91, 91, 91)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(viewSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(viewUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(viewBack))
                    .addComponent(jScrollPane1))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void sortButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sortButtonActionPerformed
        // Declaration of variables and objects
        DefaultTableModel book = (DefaultTableModel) viewTable.getModel();
        String selected = (String) sortSelect.getSelectedItem();
        String sortKey = "";

        // Switch sorting case
        if ("Book ID".equals(selected)) {
            sortKey = "bookid";
        } else if ("Title".equals(selected)) {
            sortKey = "title";
        } else if ("Quantity".equals(selected)) {
            sortKey = "quantity";
        }
        
        // Sort books method
        get.sortBooks(sortKey); 

        // Output sorted book list
        for (int j = get.GetRow() - 1; j >= 0; j--) {
            book.removeRow(j);
        }
        outputBookSorted();
    }//GEN-LAST:event_sortButtonActionPerformed

    private void viewSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewSearchActionPerformed
        Search search = new Search();
        search.show();
        dispose();
    }//GEN-LAST:event_viewSearchActionPerformed

    private void viewBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewBackActionPerformed
        Inventory inventory = new Inventory();
        inventory.backInventory();
        dispose();
    }//GEN-LAST:event_viewBackActionPerformed

    private void viewUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewUpdateActionPerformed
        BookAccess update = new BookAccess();
        update.show();
        dispose();
    }//GEN-LAST:event_viewUpdateActionPerformed

    private void sortSelectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sortSelectActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sortSelectActionPerformed

    private void viewSearch1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewSearch1ActionPerformed
        // Declaration of variables and objects
        DefaultTableModel book = (DefaultTableModel)viewTable.getModel();
        BookInfo books[] = get.viewCurrentAccessedBook();
        book.setRowCount(0);
        
        // Output book list
        for(int i=0; i<books.length; i++)
        {
            Object[] data = 
            {
                books[i].getBookID(),
                books[i].getBookTitle(),
                books[i].getBookAuthor(),
                books[i].getBookPublisher(),
                books[i].getBookCategory(),
                books[i].getBookISBN(),
                books[i].getBookQuantity(),
                books[i].getCostPrice(),
                books[i].getSellPrice()
            };
            book.addRow(data);
        }
    }//GEN-LAST:event_viewSearch1ActionPerformed

    public static void main(String args[]) {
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
            java.util.logging.Logger.getLogger(BookListing.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BookListing.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BookListing.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BookListing.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BookListing().setVisible(true);
            }
        });
    }
    
    public void outputBookListing()
    {
        // Declaration of variables and objects
        DefaultTableModel book = (DefaultTableModel)viewTable.getModel();
        BookInfo books[] = get.viewAllBook();
        book.setRowCount(0);
        
        // Output book list
        for(int i=0; i<books.length; i++)
        {
            Object[] data = 
            {
                books[i].getBookID(),
                books[i].getBookTitle(),
                books[i].getBookAuthor(),
                books[i].getBookPublisher(),
                books[i].getBookCategory(),
                books[i].getBookISBN(),
                books[i].getBookQuantity(),
                books[i].getCostPrice(),
                books[i].getSellPrice()
            };
            book.addRow(data);
        }
    }
    
    public void outputBookSorted()
    {
        // Declaration of variables and objects
        DefaultTableModel book = (DefaultTableModel)viewTable.getModel();
        BookInfo books[] = get.viewSortedBook();
        book.setRowCount(0);
        
        // Output book list
        for(int i=0; i<books.length; i++)
        {
            Object[] data = 
            {
                books[i].getBookID(),
                books[i].getBookTitle(),
                books[i].getBookAuthor(),
                books[i].getBookPublisher(),
                books[i].getBookCategory(),
                books[i].getBookISBN(),
                books[i].getBookQuantity(),
                books[i].getCostPrice(),
                books[i].getSellPrice()
            };
            book.addRow(data);
        }
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JButton sortButton;
    private javax.swing.JComboBox<String> sortSelect;
    private javax.swing.JButton viewBack;
    private javax.swing.JButton viewSearch;
    private javax.swing.JButton viewSearch1;
    private javax.swing.JTable viewTable;
    private javax.swing.JButton viewUpdate;
    // End of variables declaration//GEN-END:variables
}
