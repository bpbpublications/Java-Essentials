class Student1 {
    String name;

    // This method mistakenly assigns the parameter to itself
    void setName(String name) {
        name = name;  
    }

    void showName() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        Student1 s1 = new Student1();
        s1.setName("Rita");
        s1.showName();  
    }
}
