import java.util.Scanner;

// User-defined Exceptions
class HrsException extends Exception {
    public HrsException(String msg) {
        super(msg);
    }
}

class MinException extends Exception {
    public MinException(String msg) {
        super(msg);
    }
}

class SecException extends Exception {
    public SecException(String msg) {
        super(msg);
    }
}

// Time class
class Time {
    int hours, minutes, seconds;

    void getTime() throws HrsException, MinException, SecException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours: ");
        hours = sc.nextInt();
        if (hours < 0 || hours > 24) {
            throw new HrsException("InvalidHourException: hour is not between 0 and 24");
        }

        System.out.print("Enter minutes: ");
        minutes = sc.nextInt();
        if (minutes < 0 || minutes > 60) {
            throw new MinException("InvalidMinuteException: minute is not between 0 and 60");
        }

        System.out.print("Enter seconds: ");
        seconds = sc.nextInt();
        if (seconds < 0 || seconds > 60) {
            throw new SecException("InvalidSecondException: second is not between 0 and 60");
        }

        System.out.println("Correct Time -> " + hours + ":" + minutes + ":" + seconds);
    }

    public static void main(String[] args) {
        Time t = new Time();

        try {
            t.getTime();
        } 
        catch (HrsException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e.getMessage());
        }
        catch (MinException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e.getMessage());
        }
        catch (SecException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}