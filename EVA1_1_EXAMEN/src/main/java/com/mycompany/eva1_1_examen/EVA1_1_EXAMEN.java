/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_1_examen;

/**
 *
 * @author bisonte
 */
public class EVA1_1_EXAMEN {

    public static void main(String[] args) {
        TestCovid persona1 = new TestCovid(25, false, 60.8, 1.82);
        TestCovid persona2 = new TestCovid(80, false, 50.8, 1.62);
        TestCovid persona3 = new TestCovid(32, true, 62.1, 1.75);
        
        persona1.calcularPersonaRiesgo();
        persona2.calcularPersonaRiesgo();
        persona3.calcularPersonaRiesgo();
    }
}
