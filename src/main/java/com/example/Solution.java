/*
* File: Solution.java
* Author: Csoda Elemér
* Copyright: 2026, Csoda Elemér
* Group: Szoft II-E
* Date: 2026-02-02
* Github: https://github.com/csoda12345/
* Licenc: MIT
*/
package com.example;

import java.util.Scanner;

public class Solution {
    public static void task01() {
        System.out.println("Csoda Elemér, II-E, 2026-02-02");
        System.out.println("Feladat 0301 megoldása");

        Scanner sc = new Scanner(System.in);

        System.out.print("Sugár: ");
        String radiusStr = sc.nextLine();
        double radius = Double.parseDouble(radiusStr);

        System.out.print("Magasság: ");
        String heightStr = sc.nextLine();
        double height = Double.parseDouble(heightStr);

        double volume = 1.0/3.0 * 
        Math.pow(radius, 2) * 
        Math.PI * height;

        // System.out.println("Térfogat: " + volume);
        System.out.printf("Térfogat: %20.2f\n", volume);

    }
    
}
