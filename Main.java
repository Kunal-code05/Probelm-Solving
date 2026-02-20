package Problems;
//Problem Statement:
//Write a Java program that calculates the average marks of a student and determines the grade based on the
//following criteria:
public class Main
{
    static void main(String[] args) {

        int Maths = 80;
        int Science = 85;
        int History = 90;

        int marks = (Maths + Science + History) / 3;


        if (marks >= 90) {
            System.out.println("Average Marks :" + marks);
            System.out.println("Grade:A");

        } else if (marks >= 70 && marks <= 89) {
            System.out.println("Average Marks :" + marks);
            System.out.println("Grade:B");
        } else if (marks >= 50 && marks <= 69) {
            System.out.println("Average Marks :" + marks);
            System.out.println("Grade:C");
        } else if (marks >= 30 && marks <= 49) {
            System.out.println("Average Marks :" + marks);
            System.out.println("Grade:D");
        } else {
            System.out.println("Average Marks :" + marks);
            System.out.println("Grade:E");
        }


//
//    Problem 2: Leap Year
//    Problem Statement:
//    Write a Java program that checks whether the year is a leap year or not. A year is a leap year if:
//    It is divisible by 4, but not divisible by 100, or
//    It is divisible by 400.


      // Code for leap year
        int Year = 2024;
        if(Year % 4 == 0 && Year % 100 != 0 )
        {
            System.out.println(Year+" " + "is a leap year");
        }else if (Year % 400 != 0)
        {
            System.out.println(Year+" " + "is not a leap year");
        };

       // It is for not a leap year
        int Year1 = 1900;
        if(Year1 % 4 == 0 && Year1 % 100 != 0 )
        {
            System.out.println(Year1+" " + "is a leap year");
        }else if (Year1 % 400 != 0)
        {
            System.out.println(Year1+" " + "is not a leap year");
        };



//        Problem 3: Days of the Week
//        Problem Statement:
//        Write a Java program that takes an integer between 1 and 7 and prints the corresponding day of the week
//        using a switch-case statement. If the input is outside the range of 1 to 7, the program should display
//

        switch (3)
        {
            case 1 :
                System.out.println("The day is Monday");
                break;
            case 2 :
                System.out.println("The day is Tuesday");
                break;
            case 3 :
                System.out.println("The day is Wednesday");
                break;
            case 4 :
                System.out.println("The day is Thursday");
                break;
            case 5 :
                System.out.println("The day is Friday");
                break;
            case 6 :
                System.out.println("The day is Saturday");
                break;
            case 7 :
                System.out.println("The day is Sunday");
                break;
            default:
                System.out.println("Invalid day number");
        }




















    }
}
