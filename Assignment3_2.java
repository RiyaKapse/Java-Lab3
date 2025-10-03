// Abstract Class
abstract class Person {
    String name;
    int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract String getRole(); // Abstract method
}

// Interface
interface Login {
    boolean login(String username, String password);
}

// Student Class
class Student extends Person implements Login {
    String user, pass;

    Student(String name, int id, String user, String pass) {
        super(name, id);
        this.user = user;
        this.pass = pass;
    }

    String getRole() {
        return "Student";
    }

    public boolean login(String username, String password) {
        return user.equals(username) && pass.equals(password);
    }
}

// Faculty Class
class Faculty extends Person implements Login {
    String user, pass;

    Faculty(String name, int id, String user, String pass) {
        super(name, id);
        this.user = user;
        this.pass = pass;
    }

    String getRole() {
        return "Faculty";
    }

    public boolean login(String username, String password) {
        return user.equals(username) && pass.equals(password);
    }
}


public class Assignment3_2 {
    public static void main(String[] args) {
        Person p1 = new Student("Alice", 101, "alice", "123");
        Person p2 = new Faculty("Bob", 201, "bob", "456");

        // Polymorphism
        Login l1 = (Login) p1;
        Login l2 = (Login) p2;

        if (l1.login("alice", "123")) {
            System.out.println(p1.name + " (" + p1.getRole() + ") Login Successful");
        }

        if (l2.login("bob", "456")) {
            System.out.println(p2.name + " (" + p2.getRole() + ") Login Successful");
        }
    }
}
