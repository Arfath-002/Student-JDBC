package com.example.jdbc;
import lombok.Getter;
import lombok.Setter;
import java.util.Scanner;
public class InputUtil {
    public static String dbName;

    public static String createDb(Scanner sc) {
        String db = sc.nextLine();
        dbName = db;
        return dbName;
    }

    public static String getDbName() {
        return dbName;
    }

    public static void setDbName(String dbName) {
        InputUtil.dbName = dbName;
    }

    public static void insertdata() {
        Student student=new Student();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter id:");
        student.setId(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter RegNo:");
        student.setRegNo(sc.nextLine());

        System.out.println("Enter Name:");
        student.setName(sc.nextLine());

        System.out.println("Enter Dept:");
        student.setDept(sc.nextLine());
    }

}
