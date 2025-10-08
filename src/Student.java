import java.util.Objects;

public class Student implements Cloneable{
    private int rollNo;
    private String name;

    public Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    //toString
    public String toString(){
        return "[ RollNo = " + rollNo +
                ", Name = " + name + " ]";
    }
    //equals
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        Student other = (Student)obj;
        return rollNo == other.rollNo && name.equals(other.name);
    }
    //hashCode
    @Override
    public int hashCode(){
        /*int result = 17;
        result = 31 * result + rollNo;
        result = result * Objects.hashCode(name);
        return  result;*/
        return Objects.hash(rollNo, name);
    }
    @Override
    protected Object clone()  {
        int rollNo = this.rollNo;
        String name = this.name;
        Student student = new Student(rollNo, name);
        return student;
    }

    public Student(Student obj){
        this.rollNo = obj.rollNo;
        this.name = obj.name;
    }
}
