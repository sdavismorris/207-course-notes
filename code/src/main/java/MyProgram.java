import java.util.Arrays;

public  class MyProgram {
    public static class Person {
        public String name = "Unknown";
        public Person(String name){
            this.name = name;
        }

        public void personEquals(Person p) {
            System.out.println("person");
        }
    }

    public static class Student extends Person {
        public int num = 0;
        public Student(String name, int num){
            super(name);
            this.num = num;
        }
        @Override
        public void personEquals(Person s) {
            System.out.println("student");
        }

    }

    public static class Animal {
        void makeSound(Animal a) {
            System.out.println("animal sound");
        }
        void makeSound(Dog a) {
            System.out.println("hihi");
        }
    }
    public static class Dog extends Animal {
//        void makeSound(Animal a) {
//            System.out.println("a dog sound");
//        }

        void makeSound(Dog d) {
            System.out.println("dog barks");
        }
    }

    public static class Puppy extends Dog {
        void makeSound(Dog d) {
            System.out.println("puppy barks");
        }
    }


    public static void main(String[] args) {
//        Animal a = new Dog();
//        Dog d = (Dog) a;
////        a.makeSound(d);
//
//        Animal p = new Puppy();
////        p.makeSound(d);
//
//        Puppy p2 = new Puppy();
//
//        p2.makeSound(a);
        Person p = new Student("abc", 123);
        Student s = new Student("def", 456);
        p.personEquals(s);


//        Person s = new Student("abc", 0);
//        System.out.println(s.name);
//        System.out.println();
//        s.hey();
//
//        try {
//            System.out.println("B");
//            int x = 10/0;
//        } catch (ArithmeticException e) {
//            System.out.println("D");
//        }
//        int v = 2;
//        Integer z = new Integer(2);
//        System.out.println(z.equals(v));
//
//        int[][] lst = {{1,2}, {3, 4}, {4, 5}};
//        int[][] lst2 = lst.clone();
//        int[] mini = {7,8};
//        lst2[1] = mini;
//        lst2[0][0] = 2;
//        System.out.println(Arrays.toString(lst));
//        System.out.println(Arrays.toString(lst2));


    }


}
