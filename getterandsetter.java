
package methods;

class Students {
    private int age;

    
    public void setAge(int age) {
        this.age = age;
    }

   
    public int getAge() {
        return age;
    }
}

public class getterandsetter {
    public static void main(String[] args) {

        Students s = new Students();

        s.setAge(24);

        System.out.println("Age: " + s.getAge());
    }
}
