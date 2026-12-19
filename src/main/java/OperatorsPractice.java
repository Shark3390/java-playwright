public class OperatorsPractice {

    public void ifElsePractice() {
// int age =20;
// if(age <= 18) { //resolves to true/false - age is NOT equal to 18= true
// System.out.println("You are an adult");
// //take the survey from them
// //include them in your research
// }
// else {
// System.out.println("You are not 18!");
// }
//
        String myCountryName;
        myCountryName = "USA";
        if (myCountryName == "USA") { //resolves to false
            System.out.println("My country name is " + myCountryName);
        }
    }
    // java operator: =,*, -, *, /(kind 1)
    //logical operator: &&,||(AND & OR),
    // Comparison: ==, >, <, >=,<=

    //learning conditionals in java : if, else, else if, statements


    public int multiplicationFunction(int n1,
                                      int n2,
                                      int n3) {
        int results;
        results = n1 * n2 * n3;
        return n1 * n2 * n3;

    }

    public int divideFunction(int n1, int num2) {

        int result = 0;
        result = n1 / num2;
        System.out.println(result);
        return result;


    }


}
