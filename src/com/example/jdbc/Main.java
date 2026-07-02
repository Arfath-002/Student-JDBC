package com.example.jdbc;


import java.util.Scanner;

import static com.example.jdbc.InputUtil.dbName;

public class Main {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            Service service=new ServiceImpl();
            Student student=new Student();
            while(true){
                System.out.println("Welcome to crud api");
                System.out.println("1.Create Database");
                System.out.println("2.Create table");
                System.out.println("3.Insert Data");
                System.out.println("4.Update Data");
                System.out.println("5.Delete data");
                System.out.println("6.Retrieve Data");
                System.out.println("7.Exit");
                System.out.println("Enter Your Option");
                int choice=sc.nextInt();
                sc.nextLine();
                switch (choice){
                    case 1:
                        System.out.println("Enter the name of Database");
                        InputUtil.createDb(sc);
                        service.createDB(dbName);
                        break;
                    case 2:
                        service.createTable();
                        break;
                    case 3:
                        InputUtil.insertdata();
                        service.insertData(student);
                        break;
                    case 4:
                        System.out.println("Enter Register Number:");
                        String regNo = sc.nextLine();

                        System.out.println("Enter New Name:");
                        String name = sc.nextLine();

                        service.update(regNo, name);
                        break;
                    case 5:
                        System.out.println("Enter Register Number:");
                        regNo = sc.nextLine();

                        service.delete(regNo);
                        break;

                    case 6:
                        service.findall();
                        break;
                    case 7:
                        System.out.println("Exit");
                        return;
                    default:


                }
            }

        }catch(Exception e){

        }


    }
}
