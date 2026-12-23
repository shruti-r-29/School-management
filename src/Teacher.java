
class Teacher extends Person {
    private String subject;

    public Teacher(int id, String name, int age,
                   String subject) {
        super(id, name, age);
        this.subject = subject;
    }

    @Override
    public void displayDetails() {
        System.out.println("Teacher ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Subject: " + subject);
    }
}

