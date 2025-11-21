package view;

import Controller.ControlRoom;
import obs.observer;

public class helicopter extends javax.swing.JFrame implements observer {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(helicopter.class.getName());
    private ControlRoom controlroom;

    public helicopter(ControlRoom controlRoom) {
        initComponents();
        this.controlroom = controlRoom;
        setTitle("Helicopeter");
        setVisible(true);
        btnShootHeli.setEnabled(false);
        BtnMissileHeli.setEnabled(false);
        btnLaser.setEnabled(false);
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sldrHelicopter = new javax.swing.JSlider();
        sprSoldierHeli = new javax.swing.JSpinner();
        sprAmmoHeli = new javax.swing.JSpinner();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        checkBoxPositionH = new javax.swing.JCheckBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtMessageViewH = new javax.swing.JTextArea();
        btnSendH = new javax.swing.JButton();
        txtMessageSendH = new javax.swing.JTextField();
        btnLaser = new javax.swing.JButton();
        BtnMissileHeli = new javax.swing.JButton();
        btnShootHeli = new javax.swing.JButton();
        lblAreaHeli = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 255));

        sldrHelicopter.setMajorTickSpacing(10);
        sldrHelicopter.setOrientation(javax.swing.JSlider.VERTICAL);
        sldrHelicopter.setPaintLabels(true);
        sldrHelicopter.setPaintTicks(true);
        sldrHelicopter.setSnapToTicks(true);
        sldrHelicopter.setValue(0);

        jLabel2.setText("Soldier Count :");

        jLabel4.setText("Ammo Count :");

        checkBoxPositionH.setText("Position");
        checkBoxPositionH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkBoxPositionHActionPerformed(evt);
            }
        });

        txtMessageViewH.setColumns(20);
        txtMessageViewH.setRows(5);
        jScrollPane1.setViewportView(txtMessageViewH);

        btnSendH.setText("Send");
        btnSendH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendHActionPerformed(evt);
            }
        });

        btnLaser.setText("Laser Oparetion");

        BtnMissileHeli.setText("Missile Oparetion");
        BtnMissileHeli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnMissileHeliActionPerformed(evt);
            }
        });

        btnShootHeli.setText("Shoot");

        lblAreaHeli.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAreaHeli.setText("Area Not Cleared");

        jLabel3.setFont(new java.awt.Font("Verdana Pro Cond Black", 0, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 51, 102));
        jLabel3.setText("Helicopter");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(lblAreaHeli, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtMessageSendH, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSendH, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(btnShootHeli, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnLaser, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(BtnMissileHeli, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(83, 83, 83)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(checkBoxPositionH)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(sprSoldierHeli, javax.swing.GroupLayout.DEFAULT_SIZE, 74, Short.MAX_VALUE)
                                            .addComponent(sprAmmoHeli)))))
                            .addComponent(jScrollPane1))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(sldrHelicopter, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(64, 64, 64))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(sprSoldierHeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(sprAmmoHeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(checkBoxPositionH)
                        .addGap(243, 243, 243))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(sldrHelicopter, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblAreaHeli)
                                .addGap(24, 24, 24)
                                .addComponent(btnShootHeli, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(BtnMissileHeli)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnLaser)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtMessageSendH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnSendH))))
                        .addGap(79, 79, 79))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnMissileHeliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnMissileHeliActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnMissileHeliActionPerformed

    private void checkBoxPositionHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkBoxPositionHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_checkBoxPositionHActionPerformed

    private void btnSendHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendHActionPerformed
        String msg = "Helicopter :"+txtMessageSendH.getText();
        controller.defenceMsg(msg);
    }//GEN-LAST:event_btnSendHActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnMissileHeli;
    private javax.swing.JButton btnLaser;
    private javax.swing.JButton btnSendH;
    private javax.swing.JButton btnShootHeli;
    private javax.swing.JCheckBox checkBoxPositionH;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAreaHeli;
    private javax.swing.JSlider sldrHelicopter;
    private javax.swing.JSpinner sprAmmoHeli;
    private javax.swing.JSpinner sprSoldierHeli;
    private javax.swing.JTextField txtMessageSendH;
    private javax.swing.JTextArea txtMessageViewH;
    // End of variables declaration//GEN-END:variables

    @Override
    public void areaClear(boolean AreaClear) {
        if (AreaClear) {
            lblAreaHeli.setText("Area Cleared");
        } else {
            lblAreaHeli.setText("Area Not Cleared");
        }
    }

    @Override
    public void getMsg(String Msg) {
        txtMessageViewH.append("Main controller:" + Msg + "\n");
    }

    @Override
    public void setPosition(int Position) {
        if (checkBoxPositionH.isSelected()) {
            if (Position > 60) {
                btnShootHeli.setEnabled(true);
                BtnMissileHeli.setEnabled(true);
                btnLaser.setEnabled(true);

            } else if (Position > 40) {
                btnShootHeli.setEnabled(true);
                BtnMissileHeli.setEnabled(true);

            } else if(Position>20){
            btnShootHeli.setEnabled(true);
            
            }
            if(Position<20){
            btnShootHeli.setEnabled(false);
            BtnMissileHeli.setEnabled(false);
            btnLaser.setEnabled(false);
            }
            else if(Position<40){
            btnLaser.setEnabled(false);
            BtnMissileHeli.setEnabled(false);
            }
            else if(Position<60){

            btnLaser.setEnabled(false);
            }
                
        }
    }



    @Override
    public void sendPrivateMsg(String defenceName, String msg) {
        if("Helicopter".equals(defenceName)){
        txtMessageViewH.append("Main controller:" + msg + "\n");
        }
    }
}
