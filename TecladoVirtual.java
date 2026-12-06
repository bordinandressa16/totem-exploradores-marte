package apresentacao;

import java.util.ArrayList;
import java.util.Dictionary;

public class TecladoVirtual extends javax.swing.JDialog
{

    public static String texto;

    public TecladoVirtual(java.awt.Frame parent, boolean modal)
    {
        super(parent, modal);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        jPanel1 = new javax.swing.JPanel();
        numero1 = new javax.swing.JButton();
        numero2 = new javax.swing.JButton();
        numero3 = new javax.swing.JButton();
        numero4 = new javax.swing.JButton();
        numero5 = new javax.swing.JButton();
        numero6 = new javax.swing.JButton();
        numero7 = new javax.swing.JButton();
        numero8 = new javax.swing.JButton();
        numero9 = new javax.swing.JButton();
        numero0 = new javax.swing.JButton();
        q = new javax.swing.JButton();
        w = new javax.swing.JButton();
        e = new javax.swing.JButton();
        r = new javax.swing.JButton();
        t = new javax.swing.JButton();
        y = new javax.swing.JButton();
        u = new javax.swing.JButton();
        i = new javax.swing.JButton();
        o = new javax.swing.JButton();
        p = new javax.swing.JButton();
        a = new javax.swing.JButton();
        s = new javax.swing.JButton();
        d = new javax.swing.JButton();
        f = new javax.swing.JButton();
        g = new javax.swing.JButton();
        h = new javax.swing.JButton();
        j = new javax.swing.JButton();
        k = new javax.swing.JButton();
        l = new javax.swing.JButton();
        apagar = new javax.swing.JButton();
        z = new javax.swing.JButton();
        x = new javax.swing.JButton();
        c = new javax.swing.JButton();
        v = new javax.swing.JButton();
        b = new javax.swing.JButton();
        n = new javax.swing.JButton();
        m = new javax.swing.JButton();
        ponto = new javax.swing.JButton();
        barra = new javax.swing.JButton();
        espaco = new javax.swing.JButton();
        textoEntrada = new javax.swing.JTextField();
        enter = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setLayout(new java.awt.GridLayout(4, 10));

        numero1.setText("1");
        numero1.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero1ActionPerformed(evt);
            }
        });
        jPanel1.add(numero1);

        numero2.setText("2");
        numero2.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero2ActionPerformed(evt);
            }
        });
        jPanel1.add(numero2);

        numero3.setText("3");
        numero3.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero3ActionPerformed(evt);
            }
        });
        jPanel1.add(numero3);

        numero4.setText("4");
        numero4.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero4ActionPerformed(evt);
            }
        });
        jPanel1.add(numero4);

        numero5.setText("5");
        numero5.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero5ActionPerformed(evt);
            }
        });
        jPanel1.add(numero5);

        numero6.setText("6");
        numero6.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero6ActionPerformed(evt);
            }
        });
        jPanel1.add(numero6);

        numero7.setText("7");
        numero7.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero7ActionPerformed(evt);
            }
        });
        jPanel1.add(numero7);

        numero8.setText("8");
        numero8.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero8ActionPerformed(evt);
            }
        });
        jPanel1.add(numero8);

        numero9.setText("9");
        numero9.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero9ActionPerformed(evt);
            }
        });
        jPanel1.add(numero9);

        numero0.setText("0");
        numero0.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numero0ActionPerformed(evt);
            }
        });
        jPanel1.add(numero0);

        q.setText("Q");
        q.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                qActionPerformed(evt);
            }
        });
        jPanel1.add(q);

        w.setText("W");
        w.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                wActionPerformed(evt);
            }
        });
        jPanel1.add(w);

        e.setText("E");
        e.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                eActionPerformed(evt);
            }
        });
        jPanel1.add(e);

        r.setText("R");
        r.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                rActionPerformed(evt);
            }
        });
        jPanel1.add(r);

        t.setText("T");
        t.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                tActionPerformed(evt);
            }
        });
        jPanel1.add(t);

        y.setText("Y");
        y.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                yActionPerformed(evt);
            }
        });
        jPanel1.add(y);

        u.setText("U");
        u.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                uActionPerformed(evt);
            }
        });
        jPanel1.add(u);

        i.setText("I");
        i.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                iActionPerformed(evt);
            }
        });
        jPanel1.add(i);

        o.setText("O");
        o.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                oActionPerformed(evt);
            }
        });
        jPanel1.add(o);

        p.setText("P");
        p.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                pActionPerformed(evt);
            }
        });
        jPanel1.add(p);

        a.setText("A");
        a.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                aActionPerformed(evt);
            }
        });
        jPanel1.add(a);

        s.setText("S");
        s.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                sActionPerformed(evt);
            }
        });
        jPanel1.add(s);

        d.setText("D");
        d.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                dActionPerformed(evt);
            }
        });
        jPanel1.add(d);

        f.setText("F");
        f.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                fActionPerformed(evt);
            }
        });
        jPanel1.add(f);

        g.setText("G");
        g.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                gActionPerformed(evt);
            }
        });
        jPanel1.add(g);

        h.setText("H");
        h.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                hActionPerformed(evt);
            }
        });
        jPanel1.add(h);

        j.setText("J");
        j.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jActionPerformed(evt);
            }
        });
        jPanel1.add(j);

        k.setText("K");
        k.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                kActionPerformed(evt);
            }
        });
        jPanel1.add(k);

        l.setText("L");
        l.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                lActionPerformed(evt);
            }
        });
        jPanel1.add(l);

        apagar.setText("Apagar");
        apagar.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                apagarActionPerformed(evt);
            }
        });
        jPanel1.add(apagar);

        z.setText("Z");
        z.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                zActionPerformed(evt);
            }
        });
        jPanel1.add(z);

        x.setText("X");
        x.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                xActionPerformed(evt);
            }
        });
        jPanel1.add(x);

        c.setText("C");
        c.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                cActionPerformed(evt);
            }
        });
        jPanel1.add(c);

        v.setText("V");
        v.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                vActionPerformed(evt);
            }
        });
        jPanel1.add(v);

        b.setText("B");
        b.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                bActionPerformed(evt);
            }
        });
        jPanel1.add(b);

        n.setText("N");
        n.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                nActionPerformed(evt);
            }
        });
        jPanel1.add(n);

        m.setText("M");
        m.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                mActionPerformed(evt);
            }
        });
        jPanel1.add(m);

        ponto.setText(".");
        ponto.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                pontoActionPerformed(evt);
            }
        });
        jPanel1.add(ponto);

        barra.setText("/");
        barra.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                barraActionPerformed(evt);
            }
        });
        jPanel1.add(barra);

        espaco.setText("Espaço");
        espaco.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                espacoActionPerformed(evt);
            }
        });
        jPanel1.add(espaco);

        enter.setText("Enter");
        enter.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                enterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 788, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(textoEntrada)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(enter)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoEntrada)
                    .addComponent(enter, javax.swing.GroupLayout.PREFERRED_SIZE, 22, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void qActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_qActionPerformed
    {//GEN-HEADEREND:event_qActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "q");
    }//GEN-LAST:event_qActionPerformed

    private void rActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_rActionPerformed
    {//GEN-HEADEREND:event_rActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "r");
    }//GEN-LAST:event_rActionPerformed

    private void wActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_wActionPerformed
    {//GEN-HEADEREND:event_wActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "w");
    }//GEN-LAST:event_wActionPerformed

    private void hActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_hActionPerformed
    {//GEN-HEADEREND:event_hActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "h");
    }//GEN-LAST:event_hActionPerformed

    private void espacoActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_espacoActionPerformed
    {//GEN-HEADEREND:event_espacoActionPerformed
        textoEntrada.setText(textoEntrada.getText() + " ");
    }//GEN-LAST:event_espacoActionPerformed

    private void pontoActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_pontoActionPerformed
    {//GEN-HEADEREND:event_pontoActionPerformed
        textoEntrada.setText(textoEntrada.getText() + ".");
    }//GEN-LAST:event_pontoActionPerformed

    private void numero1ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero1ActionPerformed
    {//GEN-HEADEREND:event_numero1ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "1");
    }//GEN-LAST:event_numero1ActionPerformed

    private void numero2ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero2ActionPerformed
    {//GEN-HEADEREND:event_numero2ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "2");
    }//GEN-LAST:event_numero2ActionPerformed

    private void numero3ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero3ActionPerformed
    {//GEN-HEADEREND:event_numero3ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "3");
    }//GEN-LAST:event_numero3ActionPerformed

    private void numero4ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero4ActionPerformed
    {//GEN-HEADEREND:event_numero4ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "4");
    }//GEN-LAST:event_numero4ActionPerformed

    private void numero5ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero5ActionPerformed
    {//GEN-HEADEREND:event_numero5ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "5");
    }//GEN-LAST:event_numero5ActionPerformed

    private void numero6ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero6ActionPerformed
    {//GEN-HEADEREND:event_numero6ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "6");
    }//GEN-LAST:event_numero6ActionPerformed

    private void numero7ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero7ActionPerformed
    {//GEN-HEADEREND:event_numero7ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "q");
    }//GEN-LAST:event_numero7ActionPerformed

    private void numero8ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero8ActionPerformed
    {//GEN-HEADEREND:event_numero8ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "8");
    }//GEN-LAST:event_numero8ActionPerformed

    private void numero9ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero9ActionPerformed
    {//GEN-HEADEREND:event_numero9ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "9");
    }//GEN-LAST:event_numero9ActionPerformed

    private void numero0ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numero0ActionPerformed
    {//GEN-HEADEREND:event_numero0ActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "0");
    }//GEN-LAST:event_numero0ActionPerformed

    private void eActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_eActionPerformed
    {//GEN-HEADEREND:event_eActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "e");
    }//GEN-LAST:event_eActionPerformed

    private void tActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_tActionPerformed
    {//GEN-HEADEREND:event_tActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "t");
    }//GEN-LAST:event_tActionPerformed

    private void yActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_yActionPerformed
    {//GEN-HEADEREND:event_yActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "y");
    }//GEN-LAST:event_yActionPerformed

    private void uActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_uActionPerformed
    {//GEN-HEADEREND:event_uActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "u");
    }//GEN-LAST:event_uActionPerformed

    private void iActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_iActionPerformed
    {//GEN-HEADEREND:event_iActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "i");
    }//GEN-LAST:event_iActionPerformed

    private void oActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_oActionPerformed
    {//GEN-HEADEREND:event_oActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "o");
    }//GEN-LAST:event_oActionPerformed

    private void pActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_pActionPerformed
    {//GEN-HEADEREND:event_pActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "p");
    }//GEN-LAST:event_pActionPerformed

    private void aActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_aActionPerformed
    {//GEN-HEADEREND:event_aActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "a");
    }//GEN-LAST:event_aActionPerformed

    private void sActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_sActionPerformed
    {//GEN-HEADEREND:event_sActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "s");
    }//GEN-LAST:event_sActionPerformed

    private void dActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_dActionPerformed
    {//GEN-HEADEREND:event_dActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "d");
    }//GEN-LAST:event_dActionPerformed

    private void fActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_fActionPerformed
    {//GEN-HEADEREND:event_fActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "f");
    }//GEN-LAST:event_fActionPerformed

    private void gActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_gActionPerformed
    {//GEN-HEADEREND:event_gActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "g");
    }//GEN-LAST:event_gActionPerformed

    private void jActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jActionPerformed
    {//GEN-HEADEREND:event_jActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "j");
    }//GEN-LAST:event_jActionPerformed

    private void kActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_kActionPerformed
    {//GEN-HEADEREND:event_kActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "k");
    }//GEN-LAST:event_kActionPerformed

    private void lActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_lActionPerformed
    {//GEN-HEADEREND:event_lActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "l");
    }//GEN-LAST:event_lActionPerformed

    private void apagarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_apagarActionPerformed
    {//GEN-HEADEREND:event_apagarActionPerformed
        if (!textoEntrada.getText().equals(""))
        {
            textoEntrada.setText(textoEntrada.getText().substring(0, textoEntrada.getText().length() - 1));
        }
    }//GEN-LAST:event_apagarActionPerformed

    private void zActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_zActionPerformed
    {//GEN-HEADEREND:event_zActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "z");
    }//GEN-LAST:event_zActionPerformed

    private void xActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_xActionPerformed
    {//GEN-HEADEREND:event_xActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "x");
    }//GEN-LAST:event_xActionPerformed

    private void cActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_cActionPerformed
    {//GEN-HEADEREND:event_cActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "c");
    }//GEN-LAST:event_cActionPerformed

    private void vActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_vActionPerformed
    {//GEN-HEADEREND:event_vActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "v");
    }//GEN-LAST:event_vActionPerformed

    private void bActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_bActionPerformed
    {//GEN-HEADEREND:event_bActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "b");
    }//GEN-LAST:event_bActionPerformed

    private void nActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_nActionPerformed
    {//GEN-HEADEREND:event_nActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "n");
    }//GEN-LAST:event_nActionPerformed

    private void mActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_mActionPerformed
    {//GEN-HEADEREND:event_mActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "m");
    }//GEN-LAST:event_mActionPerformed

    private void barraActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_barraActionPerformed
    {//GEN-HEADEREND:event_barraActionPerformed
        textoEntrada.setText(textoEntrada.getText() + "/");
    }//GEN-LAST:event_barraActionPerformed

    private void enterActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_enterActionPerformed
    {//GEN-HEADEREND:event_enterActionPerformed
        texto = textoEntrada.getText();
        this.dispose();
    }//GEN-LAST:event_enterActionPerformed

    public static void main(String args[])
    {

        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                TecladoVirtual dialog = new TecladoVirtual(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton a;
    private javax.swing.JButton apagar;
    private javax.swing.JButton b;
    private javax.swing.JButton barra;
    private javax.swing.JButton c;
    private javax.swing.JButton d;
    private javax.swing.JButton e;
    private javax.swing.JButton enter;
    private javax.swing.JButton espaco;
    private javax.swing.JButton f;
    private javax.swing.JButton g;
    private javax.swing.JButton h;
    private javax.swing.JButton i;
    private javax.swing.JButton j;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton k;
    private javax.swing.JButton l;
    private javax.swing.JButton m;
    private javax.swing.JButton n;
    private javax.swing.JButton numero0;
    private javax.swing.JButton numero1;
    private javax.swing.JButton numero2;
    private javax.swing.JButton numero3;
    private javax.swing.JButton numero4;
    private javax.swing.JButton numero5;
    private javax.swing.JButton numero6;
    private javax.swing.JButton numero7;
    private javax.swing.JButton numero8;
    private javax.swing.JButton numero9;
    private javax.swing.JButton o;
    private javax.swing.JButton p;
    private javax.swing.JButton ponto;
    private javax.swing.JButton q;
    private javax.swing.JButton r;
    private javax.swing.JButton s;
    private javax.swing.JButton t;
    private javax.swing.JTextField textoEntrada;
    private javax.swing.JButton u;
    private javax.swing.JButton v;
    private javax.swing.JButton w;
    private javax.swing.JButton x;
    private javax.swing.JButton y;
    private javax.swing.JButton z;
    // End of variables declaration//GEN-END:variables
}
