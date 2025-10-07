public class Student {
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
}
