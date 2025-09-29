/**
 Project One: NOVID24 Recommendations
 @author: Hoang Trung Le
 @date: 9/22/2025
 @due: 9/28/2025
 @purpose: This program interviews people (height, weight, age, temperature,
 breathing difficulty, chest pain), validates input, calculates BMI
 and a Risk Score (RS), and prints a nicely formatted NOVID24 report
 and recommendation. The program repeats until the technician quits.
 */


import java.util.Scanner;

public class ProjectOne
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        // Control variable: do not use while(true), so we are going to use 'flag'
        boolean keepGoing = true;

        // Main loop will be controlled by our 'flag' condition (keepGoing) above (TRUE)
        while (keepGoing)
        {
            // Read and validate inputs
            double weight = getValidDouble(keyboard,
                    "Enter weight in pounds (must be more than 75): ", 75.0, false);

            double height = getValidDouble(keyboard,
                    "Enter height in inches (must be at least 48): ", 48.0, true);

            double age = getValidDouble(keyboard,
                    "Enter age in years (must be at least 18): ", 18.0, true);

            double temperature = getValidDouble(keyboard,
                    "Enter body temperature in Fahrenheit (must be at least 95): ", 95.0, true);

            int breathing = getValidInt(keyboard,
                    "On a scale 0-10, do you have trouble breathing / shortness of breath? ", 0, 10);

            int chestPain = getValidInt(keyboard,
                    "On a scale 0-10, are you experiencing chest pain? ", 0, 10);

            // Compute BMI and Risk Score
            double bmi = calculateBMI(weight, height);
            int rs = calculateRiskScore(bmi, age, temperature, breathing, chestPain);

            // Determine 'serve situation of breathing and chest pain' flags ( 7-> 10)
            boolean breathingSevere = (breathing >= 7 && breathing <= 10);
            boolean chestSevere = (chestPain >= 7 && chestPain <= 10);

            // Print the formatted report (Intro part of output in instruction)
            System.out.println();
            System.out.println("Your NOVID24 Report:");
            System.out.printf("Weight is %.1f pounds; Height is %.1f inches.%n", weight, height);

            // BMI line with classification when applicable
            System.out.printf("Body Mass Index value is %.1f", bmi);
            if (bmi >= 40.0)
            {
                System.out.print(", You are considered 'Very Obese.' ");
            }
            else if (bmi >= 30.0)
            {
                System.out.print(", You are considered Obese.");
            }
            System.out.println();

            // Age line and Older note when applicable
            System.out.printf("You are %.1f years old.", age);
            if (age >= 65.0)
            {
                System.out.print(" You are considered Older.");
            }
            System.out.println();



            // Temperature line and Fever/High Fever note
            System.out.printf("You reported a temperature of %.1f", temperature);
            if (temperature > 102.0)
            {
                System.out.print(", You have a High Fever.");
            }
            else if (temperature > 100.4)
            {
                System.out.print(", You have a Fever.");
            }
            System.out.println();

            // Breathing and chest pain verbal categories
            System.out.println("You reported " + symptomDescription(breathing) + " difficulty breathing.");
            System.out.println("You reported " + symptomDescription(chestPain) + " chest pain.");

            // Risk Score and recommendation
            System.out.printf("Your Risk Score is %d. Your recommendation is:%n", rs);

            // If severe symptoms present -> immediate medical attention regardless of RS
            if (breathingSevere || chestSevere)
            {
                // Always recommend immediate medical attention for severe symptoms
                System.out.println("Seek medical attention immediately.");
                if (chestSevere)
                {
                    System.out.println("Severe chest pain is serious.");
                }
                if (breathingSevere)
                {
                    System.out.println("Severe difficulty breathing is serious.");
                }
                System.out.println("You should seek immediate medical attention.");
            }
            else
            {
                // Recommendation based on RS ranges
                if (rs >= 100)
                {
                    System.out.println("Seek medical attention immediately.");
                }
                else if (rs >= 50)
                {
                    System.out.println("Get a PCR molecular test.");
                }
                else if (rs >= 20)
                {

                    System.out.println("Use over-the-counter pain relievers and cough suppressants.");
                    System.out.println("Consider getting an antigen test.");
                }
                else // rs < 20
                {
                    System.out.println("Get adequate rest and drink plenty of fluids.");
                }
            }

            // Prompt to process another person (validate Y/N)
            boolean validAnswer = false;
            while (!validAnswer)
            {
                System.out.print("\nDo you want to interview another person (Y/N)?: ");
                String answer = keyboard.nextLine();
                if (answer.length() == 0)
                {
                    System.out.println("Please enter Y (yes) or N (no).");
                    continue;
                }
                char userResponse = answer.charAt(0);
                if (userResponse == 'Y' || userResponse == 'y')
                {
                    keepGoing = true;
                    validAnswer = true;
                }
                else if (userResponse == 'N' || userResponse == 'n')
                {
                    keepGoing = false;
                    validAnswer = true;
                }
                else
                {
                    System.out.println("Please enter Y (yes) or N (no).");
                }
            }

            System.out.println(); // blank line before next person or exit


        } // end while keepGoing





        System.out.println("Program terminated. Stay safe.");

    } // end main





    /* ---------------  METHODS ------------- */



    /**
     * Reads a double value from the user and ensures it meets the specified minimum requirement.
     * Prompts repeatedly until valid input is entered.
     *
     * @param inputScanner the Scanner object used to read user input
     * @param prompt the message displayed to the user
     * @param min the minimum acceptable value
     * @param allowEqual true if values equal to min are allowed, false if strictly greater than min is required
     * @return a valid double value that meets the given requirement
     */
    public static double getValidDouble(Scanner inputScanner, String prompt, double min, boolean allowEqual)
    {
        double value = 0.0;
        boolean valid = false;
        while (!valid)
        {
            System.out.print(prompt);
            if (inputScanner.hasNextDouble())
            {
                value = inputScanner.nextDouble();
                inputScanner.nextLine();                                          // consume the rest of the line
                if (allowEqual)
                {
                    if (value >= min)
                    {
                        valid = true;
                    }
                    else
                    {
                        System.out.println("Input must be at least " + min + ". Please try again.");
                    }
                }
                else
                {
                    if (value > min)
                    {
                        valid = true;
                    }
                    else
                    {
                        System.out.println("Input must be greater than " + min + ". Please try again.");
                    }
                }
            }
            else
            {
                System.out.println("Invalid input. Please enter a numeric value.");
                inputScanner.nextLine();
            }
        }
        return value;
    }


    /**
     * Reads an integer from the user and ensures it is within the given range [low, high].
     * Prompts repeatedly until valid input is entered.
     *
     * @param inputScanner the Scanner object used to read user input
     * @param prompt the message displayed to the user
     * @param low the lowest acceptable integer (inclusive)
     * @param high the highest acceptable integer (inclusive)
     * @return a valid integer within the specified range
     */

    public static int getValidInt(Scanner inputScanner, String prompt, int low, int high)
    {
        int value = 0;
        boolean valid = false;
        while (!valid)
        {
            System.out.print(prompt);
            if (inputScanner.hasNextInt())
            {
                value = inputScanner.nextInt();
                inputScanner.nextLine(); // consume rest of line
                if (value >= low && value <= high)
                {
                    valid = true;
                }
                else
                {
                    System.out.println("Input must be between " + low + " and " + high + ". Please try again.");
                }
            }
            else
            {
                System.out.println("Invalid input. Please enter an integer between " + low + " and " + high + ".");
                inputScanner.nextLine();
            }
        }
        return value;
    }


    /**
     * Calculates the Body Mass Index (BMI) using weight and height.
     * Formula: BMI = (weight * 703) / (height * height).
     *
     * @param weight the person’s weight in pounds
     * @param height the person’s height in inches
     * @return the calculated BMI value
     */


    public static double calculateBMI(double weight, double height)
    {
        return (weight * 703.0) / (height * height);
    }


    /**
     * Calculates a risk score based on BMI, age, temperature, breathing difficulty, and chest pain.
     * Risk score increases according to specific thresholds set in the program rules.
     *
     * @param bmi the calculated Body Mass Index
     * @param age the person’s age in years
     * @param temp the person’s body temperature in Fahrenheit
     * @param breathing severity of breathing difficulty (0–10 scale)
     * @param chest severity of chest pain (0–10 scale)
     * @return the computed risk score as an integer
     */

    public static int calculateRiskScore(double bmi, double age, double temp, int breathing, int chest)
    {
        int riskScore = 0;          // start with a risk score (rs) = 0

        // BMI contribution
        if (bmi >= 40.0)        //Very Obese
        {
            riskScore += 35;
        }
        else if (bmi >= 30.0)   //Obese
        {
            riskScore += 15;
        }
        else if (bmi >= 25.0)   // overweight
        {
            riskScore += 5;
        }

        // Age contribution
        if (age >= 65.0)
        {
            riskScore += 20;
        }
        else if (age >= 60.0 && age <= 64.0)
        {
            riskScore += 10;
        }
        else if (age >= 42.0 && age <= 59.0)
        {
            riskScore += 5;
        }

        // Temperature contribution
        if (temp > 102.0)
        {
            riskScore += 40;
        }
        else if (temp > 100.4)
        {
            riskScore += 25;
        }

        // Breathing difficulty
        if (breathing >= 7 && breathing <= 10)
        {
            riskScore += 40;
        }
        else if (breathing >= 4 && breathing <= 6)
        {
            riskScore += 20;
        }
        else if (breathing >= 1 && breathing <= 3)
        {
            riskScore += 10;
        }

        // Chest pain
        if (chest >= 7 && chest <= 10)
        {
            riskScore += 50;
        }
        else if (chest >= 4 && chest <= 6)
        {
            riskScore += 25;
        }
        else if (chest >= 1 && chest <= 3)
        {
            riskScore += 10;
        }

        return riskScore;
    }



    /**
     * Converts a numeric symptom score (0–10) into a descriptive label:
     * None, Mild, Moderate, or Severe.
     *
     * @param value the numeric symptom score (0–10)
     * @return a string description of the symptom severity
     */

    public static String symptomDescription(int value)
    {
        if (value == 0)
        {
            return "None";
        }
        else if (value >= 1 && value <= 3)
        {
            return "Mild";
        }
        else if (value >= 4 && value <= 6)
        {
            return "Moderate";
        }
        else                            // 7 ->10
        {
            return "Severe";
        }
    }
}
