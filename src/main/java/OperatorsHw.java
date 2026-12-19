public class OperatorsHw {

    //creating main method
    public static void main(String[] args) {

        // Q1: operator precedence (* before +)
        int q1 = 12 + 4 * 3;
        System.out.println("Q1: " + q1);            // 24

        //Q2 What is the result of 17 % 5? What does the % operator calculate?
        int result = 17 % 5;
        System.out.println("17 % 5 =" + result);

        //Q3 What will this code print?
        int result1 = 20 / 3;
        System.out.println(result1);

        //Q4 Write a Java statement that adds 10 to a variable
        // named score and saves the updated value in score.

        int score = 50; // sample starting value
        score = score + 10; // same as score += 10;
        System.out.println("Q4: " + score);// 60

        //Q5 What is the difference between && and ||?
        //true && false is false, because && needs both sides true.
        //true || false is true, because || needs only one side true.

        System.out.println("Q5 &&: " + (5 > 3 && 2 > 4));  // false
        System.out.println("Q5 ||: " + (5 > 3 || 2 > 4));  // true

        //Q6


        // Q7-9: range check
        int number = 15;
        if (number >= 10 && number <= 20) {
            System.out.println("Q7-9: In range");
        } else {
            System.out.println("Q7-9: Out of range");
        }

        /* Write a condition using || that is true when day is either
         "Saturday" or "Sunday".*/
        String day = "Saturday";                    // try "Monday" too
        if (day.equals("Saturday") || day.equals("Sunday")) {
            System.out.println("Q10: Weekend");
        } else {
            System.out.println("Q10: Weekday");
        }
    }

    }




