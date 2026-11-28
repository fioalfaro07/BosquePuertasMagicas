/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;
import controlador.ControladorLibro;
/**
 *
 * @author josin
 */
public class vistaResultados extends javax.swing.JPanel {

  private ControladorLibro controlador;
    
    public vistaResultados() {
        initComponents();
    }

    public void setControlador(ControladorLibro controlador) {
    this.controlador = controlador;
}
    
    
    public void mostrarResultados(int correctas, int incorrectas,
        int total, double porcentaje, int segundos) {

    lbl_Correctas.setText("Respuestas correctas: "
            + correctas + " de " + total);

    lbl_Incorrectas.setText("Respuestas incorrectas: "
            + incorrectas + " de " + total);

    lbl_porcentaje.setText(String.format(
            "Porcentaje de aciertos: %.2f%%", porcentaje));

    lbl_TiempoTrans.setText("Tiempo transcurrido: "
            + segundos + " segundos");
}
    
    
    
    
    
    
    
    
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lbl_Felicidades = new javax.swing.JLabel();
        lbl_TerminoAventura = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lbl_Correctas = new javax.swing.JLabel();
        lbl_Incorrectas = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lbl_porcentaje = new javax.swing.JLabel();
        lbl_TiempoTrans = new javax.swing.JLabel();
        btn_Salir = new javax.swing.JButton();
        btn_VolverJugar = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(204, 255, 204));

        lbl_Felicidades.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        lbl_Felicidades.setText("Felicidades");

        lbl_TerminoAventura.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lbl_TerminoAventura.setText("Termino la aventura con Lila");

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));

        lbl_Correctas.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        lbl_Correctas.setText("Respuestas correctas: 12 de 15");

        lbl_Incorrectas.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        lbl_Incorrectas.setText("Respuestas incorrectas: 3 de 15");

        lbl_porcentaje.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        lbl_porcentaje.setText("Porcentaje de aciertos: 80% ");

        lbl_TiempoTrans.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        lbl_TiempoTrans.setText("Tiempo transcurrido: 30 segundos");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbl_Incorrectas)
                            .addComponent(lbl_Correctas)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_TiempoTrans)
                            .addComponent(lbl_porcentaje))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lbl_Correctas)
                .addGap(28, 28, 28)
                .addComponent(lbl_Incorrectas)
                .addGap(34, 34, 34)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_porcentaje)
                .addGap(18, 18, 18)
                .addComponent(lbl_TiempoTrans)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        btn_Salir.setBackground(new java.awt.Color(255, 0, 51));
        btn_Salir.setForeground(new java.awt.Color(255, 255, 255));
        btn_Salir.setText("Salir");
        btn_Salir.addActionListener(this::btn_SalirActionPerformed);

        btn_VolverJugar.setBackground(new java.awt.Color(51, 255, 255));
        btn_VolverJugar.setText("Volver a Jugar");
        btn_VolverJugar.addActionListener(this::btn_VolverJugarActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(133, 133, 133)
                                .addComponent(lbl_Felicidades))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(118, 118, 118)
                                .addComponent(lbl_TerminoAventura)))
                        .addGap(0, 130, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btn_Salir)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btn_VolverJugar))
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_Felicidades, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_TerminoAventura)
                .addGap(27, 27, 27)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_Salir)
                    .addComponent(btn_VolverJugar)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
//salir
    private void btn_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SalirActionPerformed

System.exit(0);

    }//GEN-LAST:event_btn_SalirActionPerformed

    
    //volver a jugar
    private void btn_VolverJugarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_VolverJugarActionPerformed

        controlador.reiniciarLibro();

    }//GEN-LAST:event_btn_VolverJugarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Salir;
    private javax.swing.JButton btn_VolverJugar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lbl_Correctas;
    private javax.swing.JLabel lbl_Felicidades;
    private javax.swing.JLabel lbl_Incorrectas;
    private javax.swing.JLabel lbl_TerminoAventura;
    private javax.swing.JLabel lbl_TiempoTrans;
    private javax.swing.JLabel lbl_porcentaje;
    // End of variables declaration//GEN-END:variables
}
