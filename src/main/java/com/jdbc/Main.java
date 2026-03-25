//package com.jdbc;
//
//import com.jdbc.dto.StudentDTO;
//import com.jdbc.service.StudentService;
//import com.jdbc.service.impl.StudentServiceImpl;
//
//import java.util.List;
//
//
//import com.jdbc.dto.StudentDTO;
//import com.jdbc.service.StudentService;
//import com.jdbc.service.impl.StudentServiceImpl;
//
//import java.util.List;
//
//public class Main {
//    private StudentService studentService;
//
//    public static void main(String[] args) {
//        Main m= new Main();
//        m.run();
//    }
//    public void run(){
//        studentService = new StudentServiceImpl();
//
//        List<StudentDTO> list = studentService.findAllStudents();
//        list.forEach(System.out::println);
//    }
//}

package com.jdbc;

import com.jdbc.dto.StudentDTO;
import com.jdbc.service.StudentService;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        int choice=0;
        do{
            System.out.println("1:insert");
            System.out.println("2:delete");
            System.out.println("3:find");
            System.out.println("4:findall");
            System.out.println("0:exit");
            System.out.println("enter your option:");
            Scanner scan =new Scanner(System.in);
            choice=scan.nextInt();
            StudentService sd = new StudentService();


            switch(choice){
                case 1:
                    System.out.print("Enter the id: ");
                    int d= scan.nextInt();
                    System.out.print("Enter the name:");
                    String e= scan.next();
                    System.out.print("Enter the dept:");
                    String f= scan.next();
                    System.out.print("Enter the salary:");
                    int g=scan.nextInt();
                    System.out.print("Enter the city:");
                    String h=scan.next();
                    com.jdbc.dto.StudentDTO Stud=new com.jdbc.dto.StudentDTO(d,e,f,g,h);
                    sd.insert(stud);
                    break;
                case 2:
                    System.out.println("Enter the id");
                    int c=scan.nextInt();
                    sd.delete(c);
                    break;
                case 3:
                    System.out.println("Enter the reg no");
                    int a=scan.nextInt();
                    sd.find(a);
                    break;
                case 4:
                    sd.findall();
                    break;
                default:
                    System.out.println("incorrection option");
                    break;
            }
        }
        while(choice!=0);
    }
}
