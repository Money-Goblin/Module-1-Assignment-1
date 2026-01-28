//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        //Initializing all important variables
        String FEET = "FEET";
        String METERS = "METERS";
        double x = 1.0;
        double[] numFeet = {1.0,2.0,3.0,4.0,5.0,6.0,7.0,8.0,9.0,10.0};
        double[] numMeters = {20.0,25.0,30.0,35.0,40.0,45.0,50.0,55.0,60.0,65.0};
        //Printing title and break line rows
        System.out.printf("|%7s|%9s|%8s|%9s|%n", FEET, METERS, METERS, FEET);
        System.out.println("--------------------------------------");
        //Printing data rows of the table
        for(int n=0;n<=9;n++){
            //If statement to ensure proper formatting
            if(n<9)
                System.out.printf("|%6.3f | %7.3f | %5.3f | %7.3f |%n", numFeet[n], DistanceCalc.footToMeter(numFeet[n]), numMeters[n], DistanceCalc.meterToFoot(numMeters[n]));
            else
                System.out.printf("|%5.3f | %7.3f | %5.3f | %7.3f |%n", numFeet[n], DistanceCalc.footToMeter(numFeet[n]), numMeters[n], DistanceCalc.meterToFoot(numMeters[n]));
        }
    }
}