/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */


public class CountDays  {
    private final int Year;
    private final String Month;
    
    public CountDays(int Year , String Month) {
        this.Year = Year;
        this.Month = Month;
    }
    
    public int count() {
        int totalDays;
        
        if (Month.equals("Februari")) {
            if ((Year % 4 == 0 && Year % 100 != 0) || (Year % 400 == 0)) {
                totalDays = 29;
            } else {
                totalDays = 28;
            }
        } else if (Month.equals("April") || Month.equals("Juni") || Month.equals("September") || Month.equals("November")) {
            totalDays = 30;
        } else {
            totalDays = 31;
        }
        return totalDays;
    }
}

