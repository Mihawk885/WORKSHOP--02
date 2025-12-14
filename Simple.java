import java.util.Scanner;
public class Simple{
    public static void main(String[] args){
        int [] scores = {10,20,30,40,50 };
        System.out.println("Static score: ");
        for(int score: scores ){
            System.out.println(scores[1]);
        }
        // sum of all element
        int sum = 0;
        for(int i=0; i<scores.length; i++){
            sum = sum+scores[i];
        }
        System.out.println("The sum of all element is : " +sum);
        System.out.println("The sum of all element is : " +sum/scores.length);
        
        //highest and lowest number
        int highest=scores[0];
        int lowest=scores[0];
        for(int i=0; i<scores.length; i++){
            if(scores[1] > highest) {
                highest = scores[i];
            }
        
            if(scores[1] < lowest) {
                highest = scores[i];
            }
        }
        System.out.println("Highest is " + highest);
        System.out.println("Lowest is " + lowest);
    }      
}