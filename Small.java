import java.util.Scanner;
public class Small{
    public static void main(String[] args){
        
        int[][] marks ={{ 80 , 75 },{ 90 , 85 }} ;
        
          System.out.println(" marks table ");
          System.out.println();
          System.out.println("Students      Nepali    English");
          
          for(int i = 0; i< marks.length; i++){
              System.out.print(" students  " + (i + 1) + "     ");
              int total = 0;
              
              for(int j =0; j < marks[i].length; j++){
                  System.out.print(marks [i][j] + "     ");
                  total = total + marks[i][j];
              }
              System.out.println("    Total =  " + total);
          }
    }   
    }