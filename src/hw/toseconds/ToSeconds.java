/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hw.toseconds;

import java.util.Scanner;

/**
 *
 * @author Proko
 */
public class ToSeconds {
    public static Scanner sc = new Scanner(System.in);
    
    public static final int HRS_TO_MINS = 60;
    public static final int MINS_TO_SECS = 60;
    
    public static void main(String[] args) {
        
        //vstupní data pevně zadaná v programu
        System.out.println("Vypocet casu zavodnika z hodnot v kodu");
        System.out.println(First());
        
        //vstupní data zadaná jako parametry při spuštění programu 
        if(args.length==3){
            System.out.println("Vypocet casu zavodnika z args.");
            System.out.println(Second(args));
        }
        
        //vstupní data zadaná po spuštění programu uživatelem
        System.out.println("Pro vypocet casu zavodnika v sekundach zapiste,"
                + " kolik hodin, minut a sekund stravil na trati.");
        System.out.println(Third());
    }
    
    public static String TimeToSecs(int hours, int minutes, int seconds){
        
        int finalTime;
        
        finalTime = (hours*HRS_TO_MINS*MINS_TO_SECS)
                +(minutes*MINS_TO_SECS)+seconds;
        
        return String.format("Zavodnik dokoncil zavod za %d sekund.%n", finalTime);
    }
    
    public static int Input(String time){
        System.out.printf("%s: %n", time);
        return sc.nextInt();
    }
    
    public static String First(){
        int hours = 1;
        int minutes = 1;
        int seconds = 1;
        
        return TimeToSecs(hours,minutes,seconds);
    }
    
    public static String Second(String[] args){
        int hours;
        int minutes;
        int seconds;
        
        hours = Integer.parseInt(args[0]);
        minutes = Integer.parseInt(args[1]);
        seconds = Integer.parseInt(args[2]);
        
        return TimeToSecs(hours,minutes,seconds);
    }
    
    public static String Third(){
        int hours = Input("Hours");
        int minutes = Input("Minutes");
        int seconds = Input("Seconds");
        
        return TimeToSecs(hours,minutes,seconds);
    }
}
