package Com.Arvian.Server.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Date;

public class Job {

    @JsonProperty("userId")
    private String userId;
    @JsonProperty("jobName")
    private String jobName;
    @JsonProperty("jobType")
    private String jobType;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("place")
    private String place;
    @JsonProperty("placeType")
    private String placeType;
    @JsonProperty("active")//TODO:use checkbox in front-end
    private boolean active;
    @JsonProperty("beginWork")//TODO: use date picker in front-end
    private Date beginWork;
    @JsonProperty("endWork")//TODO: use date picker in front-end
    private Date endWork;
    @JsonProperty("description")
    private String description;
    @JsonProperty("skills")//TODO:check json property for arraylists
    private ArrayList<String> skills;
    @JsonProperty("ImWorkingHere")//TODO : use checkbox in front-end
    private boolean ImWorkingHere;

    public Job() {
    }
    public Job(String jobName, String jobType, String companyName, String place, String placeType, boolean active, Date beginWork, Date endWork, String description, boolean imWorkingHere) {
        this.jobName = jobName;
        this.jobType = jobType;
        this.companyName = companyName;
        this.place = place;
        this.placeType = placeType;
        this.active = active;
        this.beginWork = beginWork;
        this.endWork = endWork;
        this.description = description;
        this.ImWorkingHere = imWorkingHere;
        skills = new ArrayList<String>();
    }

    public void addSkill(String s){
        skills.add(s);
    }
    public void delSkill(String s){
        skills.remove(s);
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public String getPlaceType() {
        return placeType;
    }

    public void setPlaceType(String placeType) {
        this.placeType = placeType;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Date getBeginWork() {
        return beginWork;
    }

    public void setBeginWork(Date beginWork) {
        this.beginWork = beginWork;
    }

    public Date getEndWork() {
        return endWork;
    }

    public void setEndWork(Date endWork) {
        this.endWork = endWork;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ArrayList<String> getSkills() {
        return skills;
    }

    public void setSkills(ArrayList<String> skills) {
        this.skills = skills;
    }

    public boolean isImWorkingHere() {
        return ImWorkingHere;
    }

    public void setImWorkingHere(boolean imWorkingHere) {
        ImWorkingHere = imWorkingHere;
    }
}
