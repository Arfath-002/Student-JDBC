package com.example.jdbc;

import java.sql.*;

public class ServiceImpl implements Service{
    @Override
    public void createDB(String dbName) {
        String sql="create database if not exists "+dbName;
        try(Connection con=DBUtil.getConnectionToServer()){
            Statement statement= con.createStatement();
            statement.executeUpdate(sql);
            statement.close();
            System.out.println("Database created or already exist");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void createTable() {
        String sql="CREATE TABLE `student`.`new_table` (\n" +
                "  `id` INT NOT NULL,\n" +
                "  `regNo` VARCHAR(45) NOT NULL,\n" +
                "  `name` VARCHAR(45) NULL,\n" +
                "  `dept` VARCHAR(45) NULL,\n" +
                "  PRIMARY KEY (`regNo`));";
        try(Connection con=DBUtil.getConnection()){
            Statement st= con.createStatement();
            st.executeUpdate(sql);
            System.out.println("Table crerated or already exist");
            st.close();


        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void insertData(Student student) {

        try(Connection con=DBUtil.getConnection())
        {
            String sql="insert into new_table values(?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,student.getId());
            ps.setString(2,student.getRegNo());
            ps.setString(3,student.getName());
            ps.setString(4,student.getDept());
            int rowAffected=ps.executeUpdate();
            if(rowAffected>0){
                System.out.println("Inserted successfully");
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());

        }

    }

    @Override
    public void update(String regNo, String name) {
        String sql = "UPDATE new_table SET name=? WHERE regNo=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, regNo);

            int row = ps.executeUpdate();

            if (row > 0) {
                System.out.println("Updated Successfully");
            } else {
                System.out.println("No Record Found");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void delete(String regNo) {
        String sql = "DELETE FROM new_table WHERE regNo=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, regNo);

            int row = ps.executeUpdate();

            if (row > 0) {
                System.out.println("Deleted Successfully");
            } else {
                System.out.println("No Record Found");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void findall() {
        String sql = "SELECT * FROM new_table";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("Id     : " + rs.getInt("id"));
                System.out.println("RegNo  : " + rs.getString("regNo"));
                System.out.println("Name   : " + rs.getString("name"));
                System.out.println("Dept   : " + rs.getString("dept"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
}
