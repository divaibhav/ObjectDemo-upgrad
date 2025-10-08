public class StudentMain {
    public static void main(String[] args) throws CloneNotSupportedException {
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
        System.out.println("s1.hashCode() = " + s1.hashCode());
        System.out.println("s2.hashCode() = " + s2.hashCode());
        System.out.println("s5.hashCode() = " + s5.hashCode());

        //cloning
        Student s6 = (Student) s1.clone();
        System.out.println("s6 = " + s6);
        System.out.println("(s1 == s6) = " + (s1 == s6));

        Student s7CloneOfS1 = new Student(s1.getRollNo(),s1.getName());




    }
}
