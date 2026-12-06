package apresentacao;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import modelo.Estaticos;

public class frmPrincipal extends javax.swing.JDialog
{

    public frmPrincipal(java.awt.Frame parent, boolean modal)
    {
        super(parent, modal);
        initComponents();
    }

    public static String primeiraLetraMaiuscula(String str)
    {
        if (str == null || str.isEmpty())
        {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        RadioButton = new javax.swing.JRadioButtonMenuItem();
        txfNome = new javax.swing.JTextField();
        txfDataNascimento = new javax.swing.JTextField();
        lblApresentacao = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        lblDataNascimento = new javax.swing.JLabel();
        btnEntrar = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();

        RadioButton.setSelected(true);
        RadioButton.setText("Teste");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Exposição dos exploradores de Marte");
        setMinimumSize(new java.awt.Dimension(768, 528));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(768, 528));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txfNome.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txfNome.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                txfNomeMouseClicked(evt);
            }
        });
        getContentPane().add(txfNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(122, 192, 523, 36));

        txfDataNascimento.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txfDataNascimento.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                txfDataNascimentoMouseClicked(evt);
            }
        });
        getContentPane().add(txfDataNascimento, new org.netbeans.lib.awtextra.AbsoluteConstraints(122, 294, 523, 36));

        lblApresentacao.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblApresentacao.setText("<html> <div style= 'text-align: center'> <p>Bem vindo <br/> <p style='margin-top: 5'> a exposição dos Exploradores de Marte!");
        getContentPane().add(lblApresentacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 70, -1, -1));

        lblNome.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNome.setLabelFor(txfNome);
        lblNome.setText("Nome");
        getContentPane().add(lblNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(122, 170, 37, -1));

        lblDataNascimento.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDataNascimento.setLabelFor(txfDataNascimento);
        lblDataNascimento.setText("Data de Nascimento");
        getContentPane().add(lblDataNascimento, new org.netbeans.lib.awtextra.AbsoluteConstraints(122, 272, -1, -1));

        btnEntrar.setText("Entrar");
        btnEntrar.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnEntrarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEntrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 370, 120, 40));

        btnSair.setText("Sair");
        btnSair.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnSairActionPerformed(evt);
            }
        });
        getContentPane().add(btnSair, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 480, -1, 30));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txfNomeMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_txfNomeMouseClicked
    {//GEN-HEADEREND:event_txfNomeMouseClicked
        TecladoVirtual teclado = new TecladoVirtual(null, true);
        teclado.setVisible(true);
        txfNome.setText(primeiraLetraMaiuscula(TecladoVirtual.texto));
    }//GEN-LAST:event_txfNomeMouseClicked

    private void txfDataNascimentoMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_txfDataNascimentoMouseClicked
    {//GEN-HEADEREND:event_txfDataNascimentoMouseClicked
        TecladoVirtual teclado = new TecladoVirtual(null, true);
        teclado.setVisible(true);
        txfDataNascimento.setText(TecladoVirtual.texto);
    }//GEN-LAST:event_txfDataNascimentoMouseClicked

    private void btnEntrarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnEntrarActionPerformed
    {//GEN-HEADEREND:event_btnEntrarActionPerformed
        var nome = txfNome.getText();
        if (nome != null && !nome.equals(""))
        {
            Estaticos.nome = nome;
            new Resumo(null, true).setVisible(true);
            this.dispose();
        } else
        {
            JOptionPane.showMessageDialog(null, "Digite o seu nome!");
        }
    }//GEN-LAST:event_btnEntrarActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnSairActionPerformed
    {//GEN-HEADEREND:event_btnSairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSairActionPerformed

    public static void main(String args[])
    {
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                frmPrincipal dialog = new frmPrincipal(new javax.swing.JFrame(), true);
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
    private javax.swing.JRadioButtonMenuItem RadioButton;
    private javax.swing.JButton btnEntrar;
    private javax.swing.JButton btnSair;
    private javax.swing.JLabel lblApresentacao;
    private javax.swing.JLabel lblDataNascimento;
    private javax.swing.JLabel lblNome;
    private javax.swing.JTextField txfDataNascimento;
    private javax.swing.JTextField txfNome;
    // End of variables declaration//GEN-END:variables
}
