package Com.Arvian.server.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

public class User {
    @JsonProperty("id")//use email as id
    private String id;
    @JsonProperty("pass")
    private String pass;
    @JsonProperty("firstName")
    private String firstName;
    @JsonProperty("lastName")
    private String lastName;
    @JsonProperty("additionalName")
    private String additionalName;
    @JsonProperty("tamasInfo")
    private TamasInfo tamasInfo;
    @JsonProperty("picLoc")
    private String picLoc;//path of the image for profile pic

    //TODO: check how to make json for a handmade Class
    @JsonProperty("nowJob")
    private Job nowJob;
    @JsonProperty("nowEducation")
    private Education nowEducation;
    @JsonProperty("country")
    private String country;
    @JsonProperty("city")
    private String city;
    @JsonProperty("proffesion")
    private String profession;
    @JsonProperty("jobs")//TODO : check json for arraylists
    private ArrayList<Job> jobs;
    @JsonProperty("edus")//TODO : check json for arraylists
    private ArrayList<Education> edus;
    @JsonProperty("skills")//TODO : check json for arraylists
    private ArrayList<String> skills;

    @JsonProperty("header")
    private String header;
    public User(String id, String pass, String firstName, String lastName, String additionalName, String picLoc, String country, String city, String profession, String header){
        this.id = id;
        this.pass = pass;
        this.firstName = firstName;
        this.lastName = lastName;
        this.additionalName = additionalName;
        this.picLoc = picLoc;
        this.country = country;
        this.city = city;
        this.profession = profession;
        this.header = header;
    }
    public User(String id, String pass, String firstName, String lastName, String additionalName, String header) {
        this.id = id;
        this.pass = pass;
        this.firstName = firstName;
        this.lastName = lastName;
        this.additionalName = additionalName;
        this.header = header;
        jobs = new ArrayList<Job>();
        edus = new ArrayList<Education>();
        skills = new ArrayList<String>();
    }
    public User(String id, String pass, String firstName, String lastName) {
        this.id = id;
        this.pass = pass;
        this.firstName = firstName;
        this.lastName = lastName;
        jobs = new ArrayList<Job>();
        edus = new ArrayList<Education>();
        skills = new ArrayList<String>();
    }
    public User(){

    }

    public TamasInfo getTamasInfo() {
        return tamasInfo;
    }
    public Education getEducation(){
        return nowEducation;
    }
    public void setTamasInfo(TamasInfo tamasInfo) {
        this.tamasInfo = tamasInfo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAdditionalName() {
        return additionalName;
    }

    public void setAdditionalName(String additionalName) {
        this.additionalName = additionalName;
    }

    public String getPicLoc() {
        return picLoc;
    }

    public void setPicLoc(String picLoc) {
        this.picLoc = picLoc;
    }

    public Job getNowJob() {
        return nowJob;
    }

    public void setNowJob(Job nowJob) {
        this.nowJob = nowJob;
        addJob(nowJob);
    }

    public Education getNowEducation() {
        return nowEducation;
    }

    public void setNowEducation(Education nowEducation) {
        this.nowEducation = nowEducation;
        addEdu(nowEducation);
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public void addJob(Job j){
        this.jobs.add(j);
    }
    public void delJob(Job j){
        this.jobs.remove(j);
    }
    public void addEdu(Education e){
        this.edus.add(e);
    }
    public void delEdu(Education e){
        this.edus.remove(e);
    }
    public void addSkill(String s){
        this.skills.add(s);
    }
    public void delSkill(String s){
        this.skills.remove(s);
    }

    public User getNowTamas() {
        return this;
    }

    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
    }
}
