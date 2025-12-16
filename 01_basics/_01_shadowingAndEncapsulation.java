class Student{
    private int marks;

    public void setMarks(int marks){
        this.marks=marks;// marks=marks;--->The parameter marks shadows the instance variable marks. So this line assigns the parameter to itself.
    }
    public int getMarks(){
        return marks;
    }
}
public class _01_shadowingAndEncapsulation {
    public static void main(String[]args){
        Student s=new Student();
        s.setMarks(20);
        System.out.println(s.getMarks());
    }
}