/*  Suppose  you want to  associate noise loudness  measured
    in decibels with the effect of the noise. The following
    table shows the relationship between noise levels and human
    perceptions of noises. 
	
    [ Loudness in Decibels (db) ]    [ Perception ]
        50 or lower			            Quiet
        51-70			                Intrusive
        71-90			                Annoying
        91-110			                Very Annoying
        above 110			            Uncomfortable     */

import java.util.Scanner;
public class Loudness {
    public static void main(String[] args) {
        Scanner l = new Scanner(System.in);
        int loudness;

        System.out.print("\nEnter Loudness in Decibels : ");
        loudness = l.nextInt();
        l.close();

        if (loudness > 110)
            System.out.println("Uncomfortable");
        else if (loudness > 90)
            System.out.println("Very Annoying");  
        else if (loudness > 70)
            System.out.println("Annoying");  
        else if (loudness > 50)
            System.out.println("Intrusive");     
        else
            System.out.println("Quiet");   
    }
}
