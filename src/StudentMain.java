public class StudentMain {
    public static void main(String[] args) {
        Student s1 = new Student(12, "Vaibhav");
        Student s2 = s1;
        Student s3 = null;
        System.out.println(s1);
        System.out.println("s1.equals(s2) = " + s1.equals(s2));
        System.out.println("s1.equals(s3) = " + s1.equals(s3));
        Student s4 = new Student(45, "Mahesh");
        Student s5 = new Student(12, "Vaibhav");
        System.out.println("s4.equals(s1) = " + s4.equals(s1));
        System.out.println("s1.equals(s5) = " + s1.equals(s5));

        System.out.println("s1.equals(\"hello\") = " + s1.equals("hello"));



    }
}
