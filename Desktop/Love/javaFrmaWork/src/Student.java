public class Student implements Comparable<Student>{

    public int age;
    public String name;
    public int Weight;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", Weight=" + Weight +
                '}';
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(int weight) {
        Weight = weight;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return Weight;
    }

    public Student(int age, String name, int Weight){
        this.age =  age;
        this.name = name;
        this.Weight = Weight;

    }



    @Override
    public int compareTo(Student that) {

        //

        if(this.name == that.name){
            return this.name.compareTo(that.name);
        }
        return this.age - that.age;
    }
}
