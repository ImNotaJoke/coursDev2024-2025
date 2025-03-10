package TP_POO.tp04;

import java.util.ArrayList;
import java.util.List;

class Student {
    private Person pers;
    private List<Double> grades;

    public Student(Person pers, double[] grades) {
        this.pers = pers;
        this.grades = new ArrayList<>();
        for (double grade : grades) {
            this.grades.add(grade);
        }
    }

    public Student(String forename, String name, double[] grades) {
        this(new Person(forename, name), grades);
    }

    private Student(String forename, String name, double grade) {
        this(new Person(forename, name), new double[]{grade});
    }

    public double getAverage() {
        if (grades.isEmpty()) return 0;
        return grades.stream().mapToDouble(Double::doubleValue).average().orElse(0);
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public String toString() {
        return "Student[" + pers.toString() + " = " + grades + "]";
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return pers.equals(student.pers) && grades.equals(student.grades);
    }
}
