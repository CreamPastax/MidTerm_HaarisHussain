/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printgrades;

/**
 *
 * @author sivagamasrinivasan
 */
public class Grades {

    public void gradeDetail(GradeCode code) {
        System.out.println(code + " : " + code.getDescription());
    }

    // Method to print all grades
    public void printAllGrades() {
        for (GradeCode grade : GradeCode.values()) {
            gradeDetail(grade);
        }
    }
}
