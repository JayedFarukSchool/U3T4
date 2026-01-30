public class Student {
    private String name;
    private int gradeLevel;
    private String school;

    /* Write the two constructors here, as described above */
    public Student(String n, int g, String s){
        name = n;
        gradeLevel = g;
        school = s;
    }

    public Student(String n, int g){
        name = n;
        if (g<=12 && g>=9) school = "high school";
        else if (g<=8 && g>=6) school = "middle school";
        else if (g>=1 && g<=5) school = "elementary school";
        else school = "unknown";
    }

    public String studentInfo() {
        return (name + "is in grade" + gradeLevel + "and goes to " + school);
    }
}
