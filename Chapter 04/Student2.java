class Student2 {
    String name;

    // It correctly assigns the parameter to the instance variable
    void setName(String name) {
        this.name = name;  // refers to the instance variable
    }

    void showName() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        Student2 s2 = new Student2();
        s2.setName("Alex");
        s2.showName();  
    }
}
