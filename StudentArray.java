import java.util.Scanner;

public class StudentArray {
    public static void main(String[] args){
        String[] students = {"Asha", "Ramesh","Sita", "Binod", "Sabita"};
           System.out.print("Enter Student name :");
           for( String name : students){
               System.out.println(name);
           }
           System.out.println();
           System.out.println(students[2]);
        }
}