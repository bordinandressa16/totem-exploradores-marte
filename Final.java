package apresentacao;

import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;
import modelo.Estaticos;
import modelo.Pessoa;

public class Final extends javax.swing.JDialog
{

    public Final(java.awt.Frame parent, boolean modal)
    {
        super(parent, modal);
        initComponents();

        nome.setText(Estaticos.nome + "!");
        ImageIcon imagem = new ImageIcon("src/imagens/marte.png");
        imagem.setImage(imagem.getImage().getScaledInstance(lblImagem.getWidth(), lblImagem.getHeight(), 1));
        lblImagem.setIcon(imagem);

        //DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
        //Object[] dados =
        //{
        //    Estaticos.nome, Estaticos.acertos
        //};
        //modelo.addRow(dados);
        DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
        modelo.setRowCount(0);
        for (Pessoa pessoa : Estaticos.pessoas)
        {
            Object[] dados =
            {
                pessoa.nome, pessoa.acertos
            };
            modelo.addRow(dados);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        jLabel1 = new javax.swing.JLabel();
        nome = new javax.swing.JLabel();
        data_nascimento = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnHome = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        lblImagem = new javax.swing.JLabel();
        btnSair = new javax.swing.JButton();
        btnAvaliar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Exposição dos exploradores de Marte");
        setMinimumSize(new java.awt.Dimension(768, 528));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(768, 528));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Obrigado,");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 36, -1, -1));

        nome.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        nome.setText("nome");
        getContentPane().add(nome, new org.netbeans.lib.awtextra.AbsoluteConstraints(157, 36, -1, -1));
        getContentPane().add(data_nascimento, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 112, 37, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("Por comparecer em nossa exposição!");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 68, -1, -1));

        btnHome.setText("Voltar para o início");
        btnHome.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnHomeActionPerformed(evt);
            }
        });
        getContentPane().add(btnHome, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 480, -1, 30));

        jScrollPane3.setBackground(new java.awt.Color(7, 15, 43));
        jScrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        tabela.setAutoCreateRowSorter(true);
        tabela.setBackground(new java.awt.Color(213, 213, 213));
        tabela.setFont(new java.awt.Font("Segoe UI", 0, 30)); // NOI18N
        tabela.setForeground(new java.awt.Color(0, 0, 0));
        tabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {

            },
            new String []
            {
                "Nome", "Acertos"
            }
        )
        {
            boolean[] canEdit = new boolean []
            {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex)
            {
                return canEdit [columnIndex];
            }
        });
        tabela.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tabela.setFocusable(false);
        tabela.setRequestFocusEnabled(false);
        tabela.setRowHeight(30);
        tabela.setSelectionBackground(new java.awt.Color(153, 153, 153));
        tabela.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tabela.setShowHorizontalLines(true);
        tabela.setShowVerticalLines(true);
        tabela.getTableHeader().setResizingAllowed(false);
        tabela.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(tabela);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 140, 510, 270));
        getContentPane().add(lblImagem, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 390, 80, 80));

        btnSair.setText("Sair");
        btnSair.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnSairActionPerformed(evt);
            }
        });
        getContentPane().add(btnSair, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 480, -1, 30));

        btnAvaliar.setText("Nos avalie!");
        btnAvaliar.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnAvaliarActionPerformed(evt);
            }
        });
        getContentPane().add(btnAvaliar, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 480, -1, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Ranking de acertos do quiz");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 120, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnHomeActionPerformed
    {//GEN-HEADEREND:event_btnHomeActionPerformed
        Estaticos.nome = "";
        new Iniciar(null, false).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnSairActionPerformed
    {//GEN-HEADEREND:event_btnSairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSairActionPerformed

    private void btnAvaliarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnAvaliarActionPerformed
    {//GEN-HEADEREND:event_btnAvaliarActionPerformed
        new Feedback(null, false).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnAvaliarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[])
    {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try
        {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels())
            {
                if ("Nimbus".equals(info.getName()))
                {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex)
        {
            java.util.logging.Logger.getLogger(Final.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex)
        {
            java.util.logging.Logger.getLogger(Final.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex)
        {
            java.util.logging.Logger.getLogger(Final.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex)
        {
            java.util.logging.Logger.getLogger(Final.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                Final dialog = new Final(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter()
                {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e)
                    {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAvaliar;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnSair;
    private javax.swing.JLabel data_nascimento;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblImagem;
    private javax.swing.JLabel nome;
    private javax.swing.JTable tabela;
    // End of variables declaration//GEN-END:variables
}
