/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.util.ArrayList;

public class Student extends Person {

    private String nim;
    private String studyProgram;
    private ArrayList<KRS> krsList;

    public Student() {
    krsList = new ArrayList<>();
    }
    
    public Student(String idCard, String name, String nim, String studyProgram) {
        super(idCard, name);
        this.nim = nim;
        this.studyProgram = studyProgram;
        krsList = new ArrayList<>();
    }

    @Override
    public String toString() {
        return this.name;
    }

    public String getCardID() {
        return idCard;
    }

    public void setCardID(String idCard) {
        this.idCard = idCard;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getStudyProgram() {
        return studyProgram;
    }

    public void setStudyProgram(String studyProgram) {
        this.studyProgram = studyProgram;
    }

    public ArrayList<KRS> getKrsList() {
        return krsList;
    }

    public void addKRS(KRS krs) {
        krsList.add(krs);
    }
}