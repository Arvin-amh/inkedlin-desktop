package Com.Arvian.Server.data_access;

import Com.Arvian.Server.models.Job;
import java.sql.*;
import java.util.ArrayList;
import java.util.Optional;

public class JobDAO {
    private final Connection connection;

    public JobDAO() throws SQLException {
        connection = DBHandler.getConnection();
        createJobTable();
    }

    public void createJobTable() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS job (userid VARCHAR(36) PRIMARY KEY, job_name VARCHAR(255), job_type VARCHAR(255), company_name VARCHAR(255), place VARCHAR(255), place_type VARCHAR(255), active BOOLEAN, begin_work DATE, end_work DATE, description VARCHAR(500), im_working_here BOOLEAN)");
        statement.executeUpdate();
    }

    public void saveJob(Job job) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("INSERT INTO job (userid, job_name, job_type, company_name, place, place_type, active, begin_work, end_work, description, im_working_here) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        statement.setString(1, job.getUserId());
        statement.setString(2, job.getJobName());
        statement.setString(3, job.getJobType());
        statement.setString(4, job.getCompanyName());
        statement.setString(5, job.getPlace());
        statement.setString(6, job.getPlaceType());
        statement.setBoolean(7, job.isActive());
        statement.setDate(8, new java.sql.Date(job.getBeginWork().getTime()));
        statement.setDate(9, new java.sql.Date(job.getEndWork().getTime()));
        statement.setString(10, job.getDescription());
        statement.setBoolean(11, job.isImWorkingHere());
        statement.executeUpdate();
    }

    public void deleteJob(String userid) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM job WHERE userid = ?");
        statement.setString(1, userid);
        statement.executeUpdate();
    }

    public void updateJob(Job job) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("UPDATE job SET job_name = ?, job_type = ?, company_name = ?, place = ?, place_type = ?, active = ?, begin_work = ?, end_work = ?, description = ?, im_working_here = ? WHERE userid = ?");
        statement.setString(1, job.getJobName());
        statement.setString(2, job.getJobType());
        statement.setString(3, job.getCompanyName());
        statement.setString(4, job.getPlace());
        statement.setString(5, job.getPlaceType());
        statement.setBoolean(6, job.isActive());
        statement.setDate(7, new java.sql.Date(job.getBeginWork().getTime()));
        statement.setDate(8, new java.sql.Date(job.getEndWork().getTime()));
        statement.setString(9, job.getDescription());
        statement.setBoolean(10, job.isImWorkingHere());
        statement.setString(11, job.getUserId());
        statement.executeUpdate();
    }

    public Optional<Job> getJobById(String userid) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM job WHERE userid = ?");
        statement.setString(1, userid);
        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {
            Job job = new Job();
            job.setUserId(resultSet.getString("userid"));
            job.setJobName(resultSet.getString("job_name"));
            job.setJobType(resultSet.getString("job_type"));
            job.setCompanyName(resultSet.getString("company_name"));
            job.setPlace(resultSet.getString("place"));
            job.setPlaceType(resultSet.getString("place_type"));
            job.setActive(resultSet.getBoolean("active"));
            job.setBeginWork(resultSet.getDate("begin_work"));
            job.setEndWork(resultSet.getDate("end_work"));
            job.setDescription(resultSet.getString("description"));
            job.setImWorkingHere(resultSet.getBoolean("im_working_here"));
            return Optional.of(job);
        }

        return Optional.empty(); // Job not found
    }

    public ArrayList<Job> getAllJobs() throws SQLException {
        ArrayList<Job> jobs = new ArrayList<>();
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM job");
        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            Job job = new Job();
            job.setUserId(resultSet.getString("id"));
            job.setJobName(resultSet.getString("job_name"));
            job.setJobType(resultSet.getString("job_type"));
            job.setCompanyName(resultSet.getString("company_name"));
            job.setPlace(resultSet.getString("place"));
            job.setPlaceType(resultSet.getString("place_type"));
            job.setActive(resultSet.getBoolean("active"));
            job.setBeginWork(resultSet.getDate("begin_work"));
            job.setEndWork(resultSet.getDate("end_work"));
            job.setDescription(resultSet.getString("description"));
            job.setImWorkingHere(resultSet.getBoolean("im_working_here"));
            jobs.add(job);
        }

        return jobs;
    }
}