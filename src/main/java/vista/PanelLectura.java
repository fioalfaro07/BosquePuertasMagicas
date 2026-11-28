/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import controlador.ControladorLibro;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;

/**
 *
 * @author josin y fio
 */
public class PanelLectura extends javax.swing.JPanel {

    public void cambiarEscena(String nombreImagen) {

        try {

            java.net.URL ruta = getClass().getResource(
                    "/images/" + nombreImagen
            );

            if (ruta == null) {
                throw new IOException(
                        "No se encontró la imagen: " + nombreImagen
                );
            }

            java.awt.Image imagen = ImageIO.read(ruta);

            if (imagen == null) {
                throw new IOException(
                        "No se pudo leer la imagen: " + nombreImagen
                );
            }

            java.awt.Image imagenAjustada = imagen.getScaledInstance(
                    lbl_Escena.getWidth(),
                    lbl_Escena.getHeight(),
                    java.awt.Image.SCALE_SMOOTH
            );

            lbl_Escena.setIcon(
                    new javax.swing.ImageIcon(imagenAjustada)
            );

            // Escena del búho
            btn_Continuar.setVisible(
                    nombreImagen.equals("Escena1.png")
            );

            // Escena de las puertas
            btn_Azul.setVisible(
                    nombreImagen.equals("Escena2.png")
            );

            btn_Amarillo.setVisible(
                    nombreImagen.equals("Escena2.png")
            );

            // Escena del conejo
            lbl_dialogoConejo.setVisible(
                    nombreImagen.equals("Escena3.png")
            );

            btn_Ayudar.setVisible(
                    nombreImagen.equals("Escena3.png")
            );

            btn_Dejar.setVisible(
                    nombreImagen.equals("Escena3.png")
            );

            // Escena de la tortuga
            lbl_DialogoTortuga.setVisible(
                    nombreImagen.equals("Escena4.png")
            );

            btn_Esperar.setVisible(
                    nombreImagen.equals("Escena4.png")
            );

            btn_CruzarRapido.setVisible(
                    nombreImagen.equals("Escena4.png")
            );

            lbl_Final.setVisible(false);

            switch (nombreImagen) {

                case "Escena5.png":

                    lbl_Final.setText(
                            "<html><center>¡Final de bondad!<br>"
                            + "Ayudar a los demás también nos ayuda "
                            + "a nosotros mismos.</center></html>"
                    );

                    lbl_Final.setVisible(true);
                    break;

                case "Escena6.png":

                    lbl_Final.setText(
                            "<html><center>¡Final de empatía!<br>"
                            + "Es importante comprender los sentimientos "
                            + "de los demás.</center></html>"
                    );

                    lbl_Final.setVisible(true);
                    break;

                case "Escena7.png":

                    lbl_Final.setText(
                            "<html><center>¡Final de paciencia!<br>"
                            + "Esperar puede llevarnos por un camino "
                            + "más seguro.</center></html>"
                    );

                    lbl_Final.setVisible(true);
                    break;

                case "Escena8.png":

                    lbl_Final.setText(
                            "<html><center>¡Final de aprendizaje!<br>"
                            + "Equivocarnos también nos permite "
                            + "aprender.</center></html>"
                    );

                    lbl_Final.setVisible(true);
                    break;
            }

            btn_Actividades.setVisible(
                    nombreImagen.equals("Escena5.png")
                    || nombreImagen.equals("Escena6.png")
                    || nombreImagen.equals("Escena7.png")
                    || nombreImagen.equals("Escena8.png")
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error al cargar la escena",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    //todo esto lo saque de la página de oracle, hice un pane para no tener que estar creando Jframe para cada imagen y escena

    private ControladorLibro controlador;

    public void setControlador(ControladorLibro controlador) {
        this.controlador = controlador;

    }

    public PanelLectura() {
        initComponents();

        btn_Amarillo.setVisible(false);
        btn_Azul.setVisible(false);

        //Objetos del conejo
        lbl_dialogoConejo.setVisible(false);
        btn_Ayudar.setVisible(false);
        btn_Dejar.setVisible(false);

        //Objetos de la tortuga
        lbl_DialogoTortuga.setVisible(false);
        btn_Esperar.setVisible(false);
        btn_CruzarRapido.setVisible(false);

        //Label del final y boton de actividades
        lbl_Final.setVisible(false);
        btn_Actividades.setVisible(false);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbl_dialogoConejo = new javax.swing.JLabel();
        lbl_DialogoTortuga = new javax.swing.JLabel();
        btn_Continuar = new javax.swing.JButton();
        btn_Amarillo = new javax.swing.JButton();
        btn_Azul = new javax.swing.JButton();
        btn_Ayudar = new javax.swing.JButton();
        btn_Dejar = new javax.swing.JButton();
        btn_Esperar = new javax.swing.JButton();
        btn_CruzarRapido = new javax.swing.JButton();
        btn_Actividades = new javax.swing.JButton();
        lbl_Final = new javax.swing.JLabel();
        lbl_Escena = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_dialogoConejo.setBackground(new java.awt.Color(249, 207, 207));
        lbl_dialogoConejo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_dialogoConejo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_dialogoConejo.setText("<html>Buuuh ¡Perdí mis zanahorias!<br>¿Podrías ayudarme a encontrarlas?</html>");
        lbl_dialogoConejo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 4));
        lbl_dialogoConejo.setOpaque(true);
        add(lbl_dialogoConejo, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 360, 140));

        lbl_DialogoTortuga.setBackground(new java.awt.Color(255, 204, 204));
        lbl_DialogoTortuga.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_DialogoTortuga.setText("<html>¡Alto, pequeña viajera!<br>Debes esperar a que el puente<br>se ilumine para poder cruzar.</html>");
        lbl_DialogoTortuga.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 4));
        lbl_DialogoTortuga.setOpaque(true);
        add(lbl_DialogoTortuga, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 360, 140));

        btn_Continuar.setBackground(new java.awt.Color(255, 204, 102));
        btn_Continuar.setFont(new java.awt.Font("Yu Gothic Light", 3, 14)); // NOI18N
        btn_Continuar.setText("Continuar");
        btn_Continuar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btn_Continuar.addActionListener(this::btn_ContinuarActionPerformed);
        add(btn_Continuar, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 500, 100, 40));

        btn_Amarillo.setBackground(new java.awt.Color(255, 255, 51));
        btn_Amarillo.setFont(new java.awt.Font("Yu Gothic UI", 3, 24)); // NOI18N
        btn_Amarillo.setText("Amarillo");
        btn_Amarillo.addActionListener(this::btn_AmarilloActionPerformed);
        add(btn_Amarillo, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 460, 270, 60));

        btn_Azul.setBackground(new java.awt.Color(0, 51, 255));
        btn_Azul.setFont(new java.awt.Font("Yu Gothic UI", 3, 24)); // NOI18N
        btn_Azul.setForeground(new java.awt.Color(255, 255, 255));
        btn_Azul.setText("Azul");
        btn_Azul.addActionListener(this::btn_AzulActionPerformed);
        add(btn_Azul, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 460, 270, 60));

        btn_Ayudar.setBackground(new java.awt.Color(255, 204, 51));
        btn_Ayudar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_Ayudar.setText("Seguir Adelante");
        btn_Ayudar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        btn_Ayudar.addActionListener(this::btn_AyudarActionPerformed);
        add(btn_Ayudar, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 240, 240, 50));

        btn_Dejar.setBackground(new java.awt.Color(102, 255, 102));
        btn_Dejar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_Dejar.setText("Ayudar");
        btn_Dejar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        btn_Dejar.addActionListener(this::btn_DejarActionPerformed);
        add(btn_Dejar, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, 240, 50));

        btn_Esperar.setBackground(new java.awt.Color(153, 255, 153));
        btn_Esperar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_Esperar.setText("Esperar");
        btn_Esperar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        btn_Esperar.addActionListener(this::btn_EsperarActionPerformed);
        add(btn_Esperar, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 180, 280, 50));

        btn_CruzarRapido.setBackground(new java.awt.Color(255, 153, 0));
        btn_CruzarRapido.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_CruzarRapido.setText("Cruzar Rapido");
        btn_CruzarRapido.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        btn_CruzarRapido.addActionListener(this::btn_CruzarRapidoActionPerformed);
        add(btn_CruzarRapido, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 240, 280, 50));

        btn_Actividades.setBackground(new java.awt.Color(204, 0, 204));
        btn_Actividades.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_Actividades.setForeground(new java.awt.Color(255, 255, 255));
        btn_Actividades.setText("Actividades");
        btn_Actividades.addActionListener(this::btn_ActividadesActionPerformed);
        add(btn_Actividades, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 500, 150, 40));

        lbl_Final.setBackground(new java.awt.Color(51, 255, 255));
        lbl_Final.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Final.setText("Enseñanza final");
        lbl_Final.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        lbl_Final.setOpaque(true);
        add(lbl_Final, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 10, 260, 60));

        lbl_Escena.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Escena1.png"))); // NOI18N
        add(lbl_Escena, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 938, 545));
    }// </editor-fold>//GEN-END:initComponents

    //evento del boton continuar
    private void btn_ContinuarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ContinuarActionPerformed

        if (controlador != null) {
            controlador.avanzarEscena();

        }
    }//GEN-LAST:event_btn_ContinuarActionPerformed
    //ENLIGE LA PUERTA AZUL
    private void btn_AzulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_AzulActionPerformed

        if (controlador != null) {
            controlador.elegirPuertaAzul();

        }

    }//GEN-LAST:event_btn_AzulActionPerformed
    //ELIGE LA PUERTA AMARILLA
    private void btn_AmarilloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_AmarilloActionPerformed

        if (controlador != null) {

            controlador.elegirPuertaAmarilla();
        }

    }//GEN-LAST:event_btn_AmarilloActionPerformed
    //aYUDA A L CONEJO
    private void btn_DejarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_DejarActionPerformed

        if (controlador != null) {
            controlador.ayudarConejo();

        }

    }//GEN-LAST:event_btn_DejarActionPerformed

    private void btn_AyudarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_AyudarActionPerformed

        if (controlador != null) {
            controlador.dejarConejo();

        }

    }//GEN-LAST:event_btn_AyudarActionPerformed

    //esperar en el puente
    private void btn_EsperarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_EsperarActionPerformed

        if (controlador != null) {
            controlador.esperarPuente();
        }

    }//GEN-LAST:event_btn_EsperarActionPerformed

    private void btn_CruzarRapidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CruzarRapidoActionPerformed

        if (controlador != null) {
            controlador.cruzarPuente();

        }

    }//GEN-LAST:event_btn_CruzarRapidoActionPerformed

    private void btn_ActividadesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ActividadesActionPerformed

        controlador.iniciarActividades();

    }//GEN-LAST:event_btn_ActividadesActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Actividades;
    private javax.swing.JButton btn_Amarillo;
    private javax.swing.JButton btn_Ayudar;
    private javax.swing.JButton btn_Azul;
    private javax.swing.JButton btn_Continuar;
    private javax.swing.JButton btn_CruzarRapido;
    private javax.swing.JButton btn_Dejar;
    private javax.swing.JButton btn_Esperar;
    private javax.swing.JLabel lbl_DialogoTortuga;
    private javax.swing.JLabel lbl_Escena;
    private javax.swing.JLabel lbl_Final;
    private javax.swing.JLabel lbl_dialogoConejo;
    // End of variables declaration//GEN-END:variables
}
