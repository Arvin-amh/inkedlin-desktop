package com.arvian.client;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Date;
//TODO: handel shcoolName ,fieldName should be less than 40 char,
// decripAnjoman at most 500, , descrip at most 400 , skills at most 5 ones,
public class Education {
    public Education() {
    }
    @JsonProperty("userId")
    private String userId;

    @JsonProperty("schoolName")
    private String schoolName;
    @JsonProperty("fieldName")
    private String fieldName;
    @JsonProperty("beginEdu")//TODO : use date picker in front-end
    private Date beginEdu;
    @JsonProperty("endEdu")//TODO: ise date picker in front-end
    private Date endEdu;
    @JsonProperty("grade")//TODO: handel the period of grades in front-end
    private double grade;
    @JsonProperty("description")
    private String description;
    @JsonProperty("decriptionAnjoman")
    private String descriptionAnjoman;
    @JsonProperty("ImStudingThis")//TODO : use checkbox in front-end
    private boolean ImStudingThis;
    @JsonProperty("Skills")//todo:check jsonproperty for arraylists
    private ArrayList<String> skills;

    public Education(String userId, String schoolName, String fieldName, double grade, String description, String descriptionAnjoman, boolean imStudingThis) {
        this.userId = userId;
        this.schoolName = schoolName;
        this.fieldName = fieldName;
        this.grade = grade;
        this.description = description;
        this.descriptionAnjoman = descriptionAnjoman;
        ImStudingThis = imStudingThis;
    }
    public Education(String userId, String schoolName, String fieldName, Date beginEdu, Date endEdu, double grade, String description, String descriptionAnjoman, boolean imStudingThis) {
        this.userId = userId;
        this.schoolName = schoolName;
        this.fieldName = fieldName;
        this.beginEdu = beginEdu;
        this.endEdu = endEdu;
        this.grade = grade;
        this.description = description;
        this.descriptionAnjoman = descriptionAnjoman;
        ImStudingThis = imStudingThis;
    }

    public Education(String schoolName, String fieldName, Date beginEdu, Date endEdu, double grade, String description, String descriptionAnjoman, boolean imStudingThis) {
        this.schoolName = schoolName;
        this.fieldName = fieldName;
        this.beginEdu = beginEdu;
        this.endEdu = endEdu;
        this.grade = grade;
        this.description = description;
        this.descriptionAnjoman = descriptionAnjoman;
        this.ImStudingThis = imStudingThis;
        skills = new ArrayList<String>();
    }

    public Education(String userId, String schoolName, String fieldName) {
        this.userId = userId;
        this.schoolName = schoolName;
        this.fieldName = fieldName;
        skills = new ArrayList<String>();
    }

    public void addSkill(String s){
        this.skills.add(s);
    }
    public void dellSkill(String s){
        this.skills.remove(s);
    }
    public int getSkillsSize(){
        return skills.size();
    }
    @Override public String toString(){
        return "Education{" +
                "id='" + userId + '\'' +
                "schoolName='" + schoolName + '\'' +
                ", fieldName='" + fieldName + '\'' +
                '}';
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String id) {
        this.userId = id;
    }
    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public Date getBeginEdu() {
        return beginEdu;
    }

    public void setBeginEdu(Date beginEdu) {
        this.beginEdu = beginEdu;
    }

    public Date getEndEdu() {
        return endEdu;
    }

    public void setEndEdu(Date endEdu) {
        this.endEdu = endEdu;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescriptionAnjoman() {
        return descriptionAnjoman;
    }

    public void setDescriptionAnjoman(String descriptionAnjoman) {
        this.descriptionAnjoman = descriptionAnjoman;
    }

    public boolean isImStudingThis() {
        return ImStudingThis;
    }

    public void setImStudingThis(boolean imStudingThis) {
        ImStudingThis = imStudingThis;
    }

    public ArrayList<String> getSkills() {
        return skills;
    }

    public void setSkills(ArrayList<String> skills) {
        this.skills = skills;
    }
}
