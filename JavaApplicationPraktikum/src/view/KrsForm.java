/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.CourseController;
import controller.KrsController;
import controller.LecturerController;
import controller.StudentController;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import model.Course;
import model.KRS;
import model.Lecturer;
import model.Student;
import view.DashboardForm;
/**
 *
 * @author LoQ
 */
public class KrsForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(KrsForm.class.getName());
 
    private KrsController krsController;
    private StudentController studentController;
    private CourseController courseController;
    private LecturerController lecturerController;
    private int selectedKrsID = -1;
    private List<KRS> listKrs = new java.util.ArrayList<>();
    private Student selectedStudent;
    private Course selectedCourse;
    private Lecturer selectedLecturer;
    private int currentPage = 1;
    private final int dataPerPage = 3;
    private int totalPage;
    private int totalData;

    private boolean isSearchMode = false;
 
    public KrsForm() {
    initComponents();

    krsController = new KrsController();
    studentController = new StudentController();
    courseController = new CourseController();
    lecturerController = new LecturerController();

    loadComboBoxStudents();
    loadComboBoxCourses();
    loadComboBoxLecturers();

    loadPagination();

    jLabelNimProdi.setText("-");
    jLabelKodeDanSks.setText("-");
    jLabelNilaiHuruf.setText("-");
}
     private void loadComboBoxStudents() {

    jComboBoxNama.removeAllItems();

    jComboBoxNama.addItem("-- Pilih Mahasiswa --");

    List<Student> list = studentController.getAll();

    for(Student s : list){
        jComboBoxNama.addItem(s.getName());
    }

}
     private void loadComboBoxCourses(){

    jComboBoxMataKuliah.removeAllItems();

    jComboBoxMataKuliah.addItem("-- Pilih Matakuliah --");

    List<Course> list = courseController.getAll();

    for(Course c : list){
        jComboBoxMataKuliah.addItem(c.getCourseName());
    }

}
     private void loadComboBoxLecturers(){

    jComboBoxDosenPengempu.removeAllItems();

    jComboBoxDosenPengempu.addItem("-- Pilih Dosen --");

    List<Lecturer> list = lecturerController.getAll();

    for(Lecturer l : list){
        jComboBoxDosenPengempu.addItem(l.getName());
    }

}
     private Student getSelectedStudent(){

    int index = jComboBoxNama.getSelectedIndex()-1;

    if(index<0){
        return null;
    }

    return studentController.getAll().get(index);

}
     private Course getSelectedCourse(){

    int index = jComboBoxMataKuliah.getSelectedIndex()-1;

    if(index<0){
        return null;
    }

    return courseController.getAll().get(index);

}
     private Lecturer getSelectedLecturer(){

    int index = jComboBoxDosenPengempu.getSelectedIndex()-1;

    if(index<0){
        return null;
    }

    return lecturerController.getAll().get(index);

}
   private void loadPagination(){

    isSearchMode = false;

    totalData = krsController.getTotalData();

    totalPage = (int)Math.ceil((double)totalData/dataPerPage);

    if(totalPage==0){
        totalPage=1;
    }

    int start=(currentPage-1)*dataPerPage;

    fillTable(krsController.pagination(start,dataPerPage));

}
    private void loadSearch(String keyword){

    isSearchMode=true;

    fillTable(krsController.search(keyword));

}
 
    private void fillTable(List<KRS> list) {

    listKrs = list; 

    DefaultTableModel model = (DefaultTableModel) jTableSiswa.getModel();
    model.setRowCount(0);

    for (KRS krs : list) {

        Object[] row = {
            krs.getStudent().getName(),
            krs.getCourse().getCourseName(),
            krs.getLecturer().getName(),
            krs.getSemester(),
            krs.getScore(),
            krs.getGrade()
        };

        model.addRow(row);
    }
}
 
   private void clearForm() {

    selectedKrsID = -1;
    selectedStudent = null;
    selectedCourse = null;
    selectedLecturer = null;

    jComboBoxNama.setSelectedIndex(0);
    jComboBoxMataKuliah.setSelectedIndex(0);
    jComboBoxDosenPengempu.setSelectedIndex(0);
    jComboBoxSemester.setSelectedIndex(0);

    jTextFieldNilaiSikap.setText("");
    jTextFieldNilaiUts.setText("");
    jTextFieldNilaiUas.setText("");

    jLabelNimProdi.setText("-");
    jLabelKodeDanSks.setText("-");
    jLabelNilaiHuruf.setText("-");
}
   private String getGrade(double score){

    if(score>=85){
        return "A";
    }else if(score>=70){
        return "B";
    }else if(score>=60){
        return "C";
    }else if(score>=50){
        return "D";
    }else{
        return "E";
    }

}
   private double hitungNilai() {

    try {
        double sikap = Double.parseDouble(jTextFieldNilaiSikap.getText());
        double uts = Double.parseDouble(jTextFieldNilaiUts.getText());
        double uas = Double.parseDouble(jTextFieldNilaiUas.getText());

        return (sikap + uts + uas) / 3;

    } catch (Exception e) {
        return -1;
    }
}
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabelIDNMHS = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jComboBoxNama = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jLabelNimProdi = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jComboBoxMataKuliah = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabelKODEDANSKS = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jTextFieldNilaiSikap = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jComboBoxSemester = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabelNILAIHURUF = new javax.swing.JLabel();
        jLabelKodeDanSks = new javax.swing.JLabel();
        jButtonSave = new javax.swing.JButton();
        jButtonClear = new javax.swing.JButton();
        jButtonDelete = new javax.swing.JButton();
        jLabelNilaiHuruf = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jComboBoxDosenPengempu = new javax.swing.JComboBox<>();
        jTextFieldNilaiUts = new javax.swing.JTextField();
        jTextFieldNilaiUas = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableSiswa = new javax.swing.JTable();
        jButtonNext = new javax.swing.JButton();
        jButtonPrev = new javax.swing.JButton();
        jTextFieldSearch = new javax.swing.JTextField();
        jButtonSearch = new javax.swing.JButton();
        jButtonBack = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("KRS");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabelIDNMHS.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelIDNMHS.setText("IDENTITAS MAHASISWA");

        jLabel3.setText("NAMA");

        jComboBoxNama.addActionListener(this::jComboBoxNamaActionPerformed);

        jLabel4.setText("NIM & PRODI");

        jLabelNimProdi.setText("-");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelIDNMHS)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(12, 12, 12)
                                .addComponent(jLabelNimProdi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 68, Short.MAX_VALUE)
                                .addComponent(jComboBoxNama, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(22, 22, 22))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabelIDNMHS)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jComboBoxNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelNimProdi)
                    .addComponent(jLabel4))
                .addGap(0, 49, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("IDENTITAS MATAKULIAH");

        jLabel5.setText("MATAKULIAH");

        jComboBoxMataKuliah.addActionListener(this::jComboBoxMataKuliahActionPerformed);

        jLabel6.setText("KODE DAN SKS");

        jLabel8.setText("NILAI");

        jLabel9.setText("SEMESTER");

        jComboBoxSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16" }));
        jComboBoxSemester.addActionListener(this::jComboBoxSemesterActionPerformed);

        jLabel10.setText("NILAI HURUF");

        jLabelKodeDanSks.setText("-");

        jButtonSave.setText("SAVE");
        jButtonSave.addActionListener(this::jButtonSaveActionPerformed);

        jButtonClear.setText("CLEAR");
        jButtonClear.addActionListener(this::jButtonClearActionPerformed);

        jButtonDelete.setText("DELETE");
        jButtonDelete.addActionListener(this::jButtonDeleteActionPerformed);

        jLabelNilaiHuruf.setText("-");

        jLabel7.setText("DOSEN PENGEMPU");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabelKODEDANSKS, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabelNILAIHURUF, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addComponent(jComboBoxDosenPengempu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(284, 311, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGap(60, 60, 60)
                                .addComponent(jButtonSave)
                                .addGap(18, 18, 18)
                                .addComponent(jButtonClear)
                                .addGap(18, 18, 18)
                                .addComponent(jButtonDelete)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(35, 35, 35)
                                .addComponent(jComboBoxMataKuliah, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(14, 14, 14))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jTextFieldNilaiSikap, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextFieldNilaiUts, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextFieldNilaiUas, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jComboBoxSemester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel10)
                                .addGap(34, 34, 34)
                                .addComponent(jLabelNilaiHuruf, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabelKodeDanSks, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap())))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jComboBoxMataKuliah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jComboBoxDosenPengempu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jLabelKodeDanSks)))
                    .addComponent(jLabelKODEDANSKS))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jTextFieldNilaiSikap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextFieldNilaiUts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextFieldNilaiUas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabelNILAIHURUF)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jComboBoxSemester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(jLabelNilaiHuruf))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonSave)
                    .addComponent(jButtonClear)
                    .addComponent(jButtonDelete))
                .addGap(14, 14, 14))
        );

        jTableSiswa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTableSiswa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "MAHASISWA", "MATAKULIAH", "DOSEN", "SEMESTER", "NILAI", "GRADE"
            }
        ));
        jTableSiswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableSiswaMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTableSiswa);

        jButtonNext.setText("NEXT");
        jButtonNext.addActionListener(this::jButtonNextActionPerformed);

        jButtonPrev.setText("PREV");
        jButtonPrev.addActionListener(this::jButtonPrevActionPerformed);

        jButtonSearch.setText("SEARCH");
        jButtonSearch.addActionListener(this::jButtonSearchActionPerformed);

        jButtonBack.setText("BACK");
        jButtonBack.addActionListener(this::jButtonBackActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonPrev)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonNext))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jButtonSearch)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButtonBack)
                                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)))
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(340, 340, 340)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonBack, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonSearch)))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonNext)
                    .addComponent(jButtonPrev))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBoxNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxNamaActionPerformed
    Student s=getSelectedStudent();

    if(s!=null){

        jLabelNimProdi.setText(
                s.getNim()+" - "+s.getStudyProgram());

    }else{

        jLabelNimProdi.setText("-");

    }
    // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxNamaActionPerformed

    private void jComboBoxMataKuliahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxMataKuliahActionPerformed
     Course c=getSelectedCourse();

    if(c!=null){

        jLabelKodeDanSks.setText(
                c.getCode()+" | "+c.getSks()+" SKS");

    }else{

        jLabelKodeDanSks.setText("-");

    }    // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxMataKuliahActionPerformed

    private void jButtonDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDeleteActionPerformed
    if(selectedKrsID==-1){

        JOptionPane.showMessageDialog(this,
                "Pilih data.");

        return;

    }

    int pilih=JOptionPane.showConfirmDialog(
            this,
            "Hapus data?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION);

    if(pilih==JOptionPane.YES_OPTION){

        krsController.delete(selectedKrsID);

        clearForm();

        loadPagination();

    }
  // TODO add your handling code here:
    }//GEN-LAST:event_jButtonDeleteActionPerformed

    private void jComboBoxSemesterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxSemesterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxSemesterActionPerformed

    private void jButtonSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSaveActionPerformed
      Student student = getSelectedStudent();
    Course course = getSelectedCourse();
    Lecturer lecturer = getSelectedLecturer();

    if (student == null || course == null || lecturer == null) {
        JOptionPane.showMessageDialog(this, "Lengkapi data.");
        return;
    }

    double score = hitungNilai();

    if (score == -1) {
        JOptionPane.showMessageDialog(this, "Nilai tidak valid.");
        return;
    }

    String grade = getGrade(score);

    int semester = Integer.parseInt(
            jComboBoxSemester.getSelectedItem().toString()
    );

    KRS krs = new KRS(student, lecturer, course, semester, score);

    krs.setScore(score);

    int hasil;

    if (selectedKrsID == -1) {
        hasil = krsController.insert(krs);
    } else {
        krs.setKrsID(selectedKrsID);
        hasil = krsController.update(krs, selectedKrsID);
    }

    if (hasil == 1) {
        JOptionPane.showMessageDialog(this, "Berhasil disimpan.");
    } else {
        JOptionPane.showMessageDialog(this, "Gagal disimpan.");
    }

    clearForm();
    loadPagination(); // TODO add your handling code here:
    }//GEN-LAST:event_jButtonSaveActionPerformed

    private void jButtonNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNextActionPerformed
    if(currentPage<totalPage){

        currentPage++;

        loadPagination();

    }   // TODO add your handling code here:
    }//GEN-LAST:event_jButtonNextActionPerformed

    private void jButtonClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonClearActionPerformed
       clearForm();   // TODO add your handling code here:
    }//GEN-LAST:event_jButtonClearActionPerformed

    private void jButtonPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPrevActionPerformed
     if(currentPage>1){

        currentPage--;

        loadPagination();

    }   // TODO add your handling code here:
    }//GEN-LAST:event_jButtonPrevActionPerformed

    private void jButtonSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSearchActionPerformed
    String key=jTextFieldSearch.getText();

    if(key.trim().isEmpty()){

        currentPage=1;

        loadPagination();

    }else{

        loadSearch(key);

    }    // TODO add your handling code here:
    }//GEN-LAST:event_jButtonSearchActionPerformed

    private void jTableSiswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableSiswaMouseClicked
    int row = jTableSiswa.getSelectedRow();

    if (row == -1) return;

    KRS krs = listKrs.get(row);

    selectedKrsID = krs.getKrsID();

    selectedStudent = krs.getStudent();
    selectedCourse = krs.getCourse();
    selectedLecturer = krs.getLecturer();

    jComboBoxNama.setSelectedItem(selectedStudent.getName());
    jComboBoxMataKuliah.setSelectedItem(selectedCourse.getCourseName());
    jComboBoxDosenPengempu.setSelectedItem(selectedLecturer.getName());

    jComboBoxSemester.setSelectedItem(String.valueOf(krs.getSemester()));

    jLabelNilaiHuruf.setText(krs.getGrade());// TODO add your handling code here:
    }//GEN-LAST:event_jTableSiswaMouseClicked

    private void jButtonBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBackActionPerformed
    new DashboardForm().setVisible(true);
    this.dispose();     // TODO add your handling code here:
    }//GEN-LAST:event_jButtonBackActionPerformed

    /**
     * @param args the command line arguments
     */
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new KrsForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonBack;
    private javax.swing.JButton jButtonClear;
    private javax.swing.JButton jButtonDelete;
    private javax.swing.JButton jButtonNext;
    private javax.swing.JButton jButtonPrev;
    private javax.swing.JButton jButtonSave;
    private javax.swing.JButton jButtonSearch;
    private javax.swing.JComboBox<String> jComboBoxDosenPengempu;
    private javax.swing.JComboBox<String> jComboBoxMataKuliah;
    private javax.swing.JComboBox<String> jComboBoxNama;
    private javax.swing.JComboBox<String> jComboBoxSemester;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelIDNMHS;
    private javax.swing.JLabel jLabelKODEDANSKS;
    private javax.swing.JLabel jLabelKodeDanSks;
    private javax.swing.JLabel jLabelNILAIHURUF;
    private javax.swing.JLabel jLabelNilaiHuruf;
    private javax.swing.JLabel jLabelNimProdi;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTableSiswa;
    private javax.swing.JTextField jTextFieldNilaiSikap;
    private javax.swing.JTextField jTextFieldNilaiUas;
    private javax.swing.JTextField jTextFieldNilaiUts;
    private javax.swing.JTextField jTextFieldSearch;
    // End of variables declaration//GEN-END:variables
}

