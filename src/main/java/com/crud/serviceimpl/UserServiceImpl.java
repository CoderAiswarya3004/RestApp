package com.crud.serviceimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.model.Student;
import com.crud.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	@Autowired
	private DataSource datasource;
	
	@Override
	public void saveData(Student student) {
		String sql = "INSERT into students (name , email , phone , course ) Values (?,?,?,?)";
		try( Connection connection = datasource.getConnection();
			PreparedStatement ps = connection.prepareStatement(sql)){
			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setString(3,student.getPhone());
			ps.setString(4, student.getCourse());
			ps.executeUpdate();}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new RuntimeException("Error while saving student data");
		}
	}
	@Override
	public List<Student> getAllStudent(){
		List<Student> studentlist = new ArrayList<>();
		
		String sql = "SELECT * FROM students";
		
		try(Connection connection = datasource.getConnection();
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();)
		{
			 while (rs.next()) {
		            Student student = new Student();

		            student.setName(rs.getString("name"));
		            student.setEmail(rs.getString("email"));
		            student.setPhone(rs.getString("phone"));
		            student.setCourse(rs.getString("course"));

		            studentlist.add(student);
		        }

		    } catch (Exception e) {

		        e.printStackTrace();
		        throw new RuntimeException("Error while fetching student data");
		}
		return studentlist;
	}
	
	@Override
	public Student getStudentData(long id) {
		Student student = null;
		String sql = "Select id,name,email,phone,course from students where id = ? ";
		try(Connection connection = datasource.getConnection();
			PreparedStatement ps = connection.prepareStatement(sql);){
			
			ps.setLong(1, id);
			try(ResultSet rs = ps.executeQuery()){
				 while (rs.next()) {
			            student = new Student();
			            student.setId(rs.getLong("id"));
			            student.setName(rs.getString("name"));
			            student.setEmail(rs.getString("email"));
			            student.setPhone(rs.getString("phone"));
			            student.setCourse(rs.getString("course"));
			}
		}
	}		
		catch(Exception e)
		{
			e.printStackTrace();
			throw new RuntimeException("Error while fetching student data");
		}
		return student;
	}
	
	@Override
	public void deleteStudent(long id) {
		
	}
}
