public class javaInheritanceExample extends Object {
  public static void main(String[] args) {
    Student student = new Student("John", 18);
    System.out.println(student);

    PrimarySchoolStudent primarySchoolStudent = new PrimarySchoolStudent("Tom", 8, "David");
    System.out.println(primarySchoolStudent);

  }}

class Student{
  private String name;
  private int age;

  Student(String name, int age){
    this.name = name;
    this.age = age;
  }

  @Override
  public String toString() {
    return name + " is " + age;
  }}

class PrimarySchoolStudent extends Student{
  private String parentName;

  PrimarySchoolStudent(String name , int age , String parentName){
    super(name , age);
    this.parentName = parentName;
  }

  @Override
  public String toString() {
    return parentName + "'s kid " + super.toString();
  }
}
