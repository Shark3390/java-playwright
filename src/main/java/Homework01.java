//created a class called Hw
public class Homework01 {
    //Creates variables for your name, age, and city.
    //Prints them.
    //Uses an if-else statement to check if age is 18 or older.
    //Creates an Operators object and calls a method.


    //created a main method / java basic structure
    public static void main(String[] args) {

        //Create variable

        String name = "Sharmin";
        int age = 25;
        String state = "Pennsylvania";

        //print the variables
        System.out.println("My name is " + name);
        System.out.println("My age is " + age);
        System.out.println("I am from " + state);

        //another way to write it:
        System.out.println("My name is " + name + "i am " + age + "years old. " + "I live in " + state);

        //if-else condition
        age = 23;

        if(age >= 18){ //this teaches: comparison operator(>=)
            // Conditional statements(if-else)
            System.out.println("Adult");
        }else{
            System.out.println("Minor");
        }



    }
    //Write a method named subtract that accepts two int parameters and returns their difference.

    public int subtract(int firstNum, int secondNum){
        return firstNum - secondNum;
    }


}
